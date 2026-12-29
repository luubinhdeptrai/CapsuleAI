package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.api.CurrentWardrobeSnapshot;
import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import com.capsuleai.wardrobe.application.ports.GarmentRepository;
import com.capsuleai.wardrobe.domain.Brand;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.PurchasePrice;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Implements the published {@link CurrentWardrobeSnapshot} query. Read-only. */
public final class CurrentWardrobeSnapshotService implements CurrentWardrobeSnapshot {

    private final GarmentRepository garmentRepository;

    public CurrentWardrobeSnapshotService(GarmentRepository garmentRepository) {
        this.garmentRepository = Objects.requireNonNull(garmentRepository, "garmentRepository");
    }

    @Override
    public List<OwnedGarmentSnapshot> findCurrentGarments(UUID accountId) {
        Objects.requireNonNull(accountId, "accountId");
        return garmentRepository.findCurrentByOwner(accountId, Optional.empty(), Integer.MAX_VALUE).stream()
                .map(CurrentWardrobeSnapshotService::toSnapshot)
                .toList();
    }

    @Override
    public Optional<OwnedGarmentSnapshot> findCurrentGarment(UUID accountId, UUID garmentId) {
        Objects.requireNonNull(accountId, "accountId");
        Objects.requireNonNull(garmentId, "garmentId");
        return garmentRepository.findOwned(accountId, garmentId)
                .filter(Garment::isCurrent)
                .map(CurrentWardrobeSnapshotService::toSnapshot);
    }

    @Override
    public List<OwnedGarmentSnapshot> findCurrentGarmentsByIds(UUID accountId, Collection<UUID> garmentIds) {
        Objects.requireNonNull(accountId, "accountId");
        Objects.requireNonNull(garmentIds, "garmentIds");
        if (garmentIds.isEmpty()) {
            return List.of();
        }
        Set<UUID> requested = Set.copyOf(garmentIds);
        return garmentRepository.findCurrentByOwner(accountId, Optional.empty(), Integer.MAX_VALUE).stream()
                .filter(garment -> requested.contains(garment.id()))
                .map(CurrentWardrobeSnapshotService::toSnapshot)
                .toList();
    }

    static OwnedGarmentSnapshot toSnapshot(Garment garment) {
        GarmentProfile profile = garment.profile();
        return new OwnedGarmentSnapshot(
                garment.id(),
                GarmentDisplayNames.from(profile),
                profile.category().name(),
                code(profile.subtype()),
                profile.color().name(),
                profile.materials().stream().map(Enum::name).toList(),
                code(profile.pattern()),
                profile.styles().stream().map(Enum::name).toList(),
                code(profile.fit()),
                code(profile.neckline()),
                code(profile.sleeveLength()),
                code(profile.length()),
                code(profile.silhouette()),
                profile.brand().map(Brand::value).orElse(null),
                profile.price().map(PurchasePrice::amount).orElse(null),
                profile.price().map(PurchasePrice::currencyCode).orElse(null),
                garment.photo().isPresent(),
                garment.createdAt());
    }

    private static String code(Optional<? extends ControlledValue> value) {
        return value.map(ControlledValue::name).orElse(null);
    }
}
