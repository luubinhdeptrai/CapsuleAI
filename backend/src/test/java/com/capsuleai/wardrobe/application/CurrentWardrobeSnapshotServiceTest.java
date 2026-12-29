package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.api.OwnedGarmentSnapshot;
import com.capsuleai.wardrobe.domain.Brand;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentMaterial;
import com.capsuleai.wardrobe.domain.GarmentProfile;
import com.capsuleai.wardrobe.domain.GarmentStyle;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CurrentWardrobeSnapshotServiceTest {

    @Test
    void returnsOnlyCurrentOwnedGarmentsWithDerivedDisplayName() {
        InMemoryGarmentRepository repository = new InMemoryGarmentRepository();
        CurrentWardrobeSnapshotService service = new CurrentWardrobeSnapshotService(repository);
        UUID owner = UUID.randomUUID();
        UUID other = UUID.randomUUID();

        Garment kept = Garment.confirmManualEntry(UUID.randomUUID(), owner,
                new GarmentProfile(GarmentCategory.TOPS, Optional.of(GarmentSubtype.POLO_SHIRTS),
                        GarmentColor.WHITE, Set.of(GarmentMaterial.COTTON), Optional.empty(),
                        Set.of(GarmentStyle.MINIMALIST), Optional.empty(), Optional.empty(), Optional.empty(),
                        Optional.empty(), Optional.empty(), Optional.of(new Brand("Uniqlo")), Optional.empty()),
                Instant.parse("2026-11-01T10:00:00Z"));
        Garment removed = Garment.confirmManualEntry(UUID.randomUUID(), owner,
                GarmentProfile.minimum(GarmentCategory.PANTS, GarmentColor.BLACK),
                Instant.parse("2026-11-01T11:00:00Z"));
        Garment foreign = Garment.confirmManualEntry(UUID.randomUUID(), other,
                GarmentProfile.minimum(GarmentCategory.SHOES, GarmentColor.RED),
                Instant.parse("2026-11-01T12:00:00Z"));

        repository.add(kept);
        repository.add(removed);
        repository.remove(removed.id(), Instant.parse("2026-11-02T00:00:00Z"));
        repository.add(foreign);

        List<OwnedGarmentSnapshot> all = service.findCurrentGarments(owner);
        assertThat(all).hasSize(1);
        OwnedGarmentSnapshot snapshot = all.getFirst();
        assertThat(snapshot.id()).isEqualTo(kept.id());
        assertThat(snapshot.displayName()).isEqualTo("White Polo Shirts · Uniqlo");
        assertThat(snapshot.hasPhoto()).isFalse();

        assertThat(service.findCurrentGarment(owner, kept.id())).isPresent();
        assertThat(service.findCurrentGarment(owner, removed.id())).isEmpty();
        assertThat(service.findCurrentGarment(owner, foreign.id())).isEmpty();
        assertThat(service.findCurrentGarmentsByIds(owner, List.of(kept.id(), removed.id(), foreign.id())))
                .extracting(OwnedGarmentSnapshot::id)
                .containsExactly(kept.id());
    }
}
