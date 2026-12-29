package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.application.ports.AiPhotoDraftRepository;
import com.capsuleai.wardrobe.application.ports.BulkImportRepository;
import com.capsuleai.wardrobe.application.ports.BulkImportRepository.BatchOverview;
import com.capsuleai.wardrobe.application.ports.BulkImportRepository.ItemOverview;
import com.capsuleai.wardrobe.application.ports.BulkImportRepository.LinkedPhotoState;
import com.capsuleai.wardrobe.application.ports.WardrobeTransactions;
import com.capsuleai.wardrobe.domain.AiDraftStatus;
import com.capsuleai.wardrobe.domain.AiPhotoDraft;
import com.capsuleai.wardrobe.domain.BulkImportItem;
import com.capsuleai.wardrobe.domain.BulkImportItemStatus;
import com.capsuleai.wardrobe.domain.CategorySpecificProperty;
import com.capsuleai.wardrobe.domain.ControlledValue;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentFit;
import com.capsuleai.wardrobe.domain.GarmentLength;
import com.capsuleai.wardrobe.domain.GarmentMaterial;
import com.capsuleai.wardrobe.domain.GarmentNeckline;
import com.capsuleai.wardrobe.domain.GarmentPattern;
import com.capsuleai.wardrobe.domain.GarmentSilhouette;
import com.capsuleai.wardrobe.domain.GarmentSleeveLength;
import com.capsuleai.wardrobe.domain.GarmentStyle;
import com.capsuleai.wardrobe.domain.GarmentSubtype;
import com.capsuleai.wardrobe.domain.GarmentValueProblem;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Bulk import queue progress, AI analysis review, and pre-acceptance draft editing. */
public final class BulkImportReviewService {

    public record QueueRow(
            UUID itemId,
            int position,
            Optional<UUID> photoUploadId,
            BulkImportItemStatus itemStatus,
            LinkedPhotoState photoState,
            String processingState,
            String detailLabel,
            Optional<UUID> draftId) {
    }

    public record QueueView(
            UUID batchId,
            int totalCount,
            int processedCount,
            int taggedCount,
            int queuedCount,
            int estimatedSecondsLeft,
            List<QueueRow> rows) {
    }

    public record ReviewItemView(
            UUID itemId,
            int position,
            Optional<UUID> photoUploadId,
            BulkImportItemStatus itemStatus,
            long revision,
            boolean selected,
            String reviewStatus,
            Optional<String> flagLabel,
            Optional<BigDecimal> matchConfidence,
            Optional<AiPhotoDraft> draft) {
    }

    public record ReviewView(UUID batchId, List<ReviewItemView> items) {
    }

    private final BulkImportRepository bulkImportRepository;
    private final AiPhotoDraftRepository draftRepository;
    private final AiPhotoDraftService aiPhotoDraftService;
    private final WardrobeTransactions wardrobeTransactions;
    private final Clock clock;

    public BulkImportReviewService(BulkImportRepository bulkImportRepository,
                                   AiPhotoDraftRepository draftRepository,
                                   AiPhotoDraftService aiPhotoDraftService,
                                   WardrobeTransactions wardrobeTransactions,
                                   Clock clock) {
        this.bulkImportRepository = Objects.requireNonNull(bulkImportRepository, "bulkImportRepository");
        this.draftRepository = Objects.requireNonNull(draftRepository, "draftRepository");
        this.aiPhotoDraftService = Objects.requireNonNull(aiPhotoDraftService, "aiPhotoDraftService");
        this.wardrobeTransactions = Objects.requireNonNull(wardrobeTransactions, "wardrobeTransactions");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public QueueView queue(UUID ownerAccountId, String batchIdText) {
        UUID batchId = BulkImportService.pathId(batchIdText);
        Instant now = now();
        BatchOverview overview = wardrobeTransactions.inReadOnlySnapshot(
                () -> bulkImportRepository.findOverview(ownerAccountId, batchId, now))
                .orElseThrow(BulkImportNotFoundException::new);
        Map<UUID, AiPhotoDraft> draftsByItem = latestDrafts(ownerAccountId, overview.items());

        int tagged = 0;
        int failed = 0;
        int queued = 0;
        List<QueueRow> rows = new ArrayList<>();
        for (ItemOverview itemOverview : overview.items()) {
            BulkImportItem item = itemOverview.item();
            AiPhotoDraft draft = draftsByItem.get(item.id());
            String processingState;
            String detailLabel;
            if (item.status() == BulkImportItemStatus.ACCEPTED) {
                processingState = "TAGGED";
                detailLabel = "Saved";
                tagged++;
            } else if (item.status() == BulkImportItemStatus.CANCELED) {
                processingState = "CANCELED";
                detailLabel = "Canceled";
            } else if (item.status() == BulkImportItemStatus.REVIEWABLE && draft != null) {
                if (draft.status() == AiDraftStatus.FAILED) {
                    processingState = "FAILED";
                    detailLabel = draft.flagLabel().orElse("Could not analyze");
                    failed++;
                } else {
                    processingState = "TAGGED";
                    detailLabel = draft.status() == AiDraftStatus.FLAGGED
                            ? draft.flagLabel().orElse("Needs review")
                            : "Ready for review";
                    tagged++;
                }
            } else if (item.status() == BulkImportItemStatus.REVIEWABLE) {
                processingState = "QUEUED";
                detailLabel = itemOverview.photoState() == LinkedPhotoState.READY
                        ? "Waiting for analysis" : "Photo expired";
                queued++;
            } else {
                processingState = "QUEUED";
                detailLabel = "Awaiting photo";
                queued++;
            }
            rows.add(new QueueRow(
                    item.id(),
                    item.queuePosition(),
                    item.photoUploadId(),
                    item.status(),
                    itemOverview.photoState(),
                    processingState,
                    detailLabel,
                    draft == null ? Optional.empty() : Optional.of(draft.id())));
        }
        int processed = tagged + failed;
        return new QueueView(
                overview.batch().id(),
                overview.batch().itemCount(),
                processed,
                tagged,
                queued,
                queued * 2,
                List.copyOf(rows));
    }

    public ReviewView review(UUID ownerAccountId, String batchIdText) {
        UUID batchId = BulkImportService.pathId(batchIdText);
        Instant now = now();
        BatchOverview overview = wardrobeTransactions.inReadOnlySnapshot(
                () -> bulkImportRepository.findOverview(ownerAccountId, batchId, now))
                .orElseThrow(BulkImportNotFoundException::new);
        Map<UUID, AiPhotoDraft> draftsByItem = new LinkedHashMap<>(latestDrafts(ownerAccountId, overview.items()));

        // Auto-analyze any REVIEWABLE READY item that lacks a draft yet (outside DB transaction).
        for (ItemOverview itemOverview : overview.items()) {
            BulkImportItem item = itemOverview.item();
            if (item.status() == BulkImportItemStatus.REVIEWABLE
                    && itemOverview.photoState() == LinkedPhotoState.READY
                    && item.photoUploadId().isPresent()
                    && !draftsByItem.containsKey(item.id())) {
                try {
                    AiPhotoDraft created = aiPhotoDraftService.analyzeForBulkItem(
                            ownerAccountId, item.id(), item.photoUploadId().get());
                    draftsByItem.put(item.id(), created);
                } catch (PhotoUploadNotFoundException | PhotoUploadNotUsableException ignored) {
                    // Photo became unavailable between snapshot and analysis; leave draft empty.
                }
            }
        }

        List<ReviewItemView> items = overview.items().stream()
                .map(itemOverview -> toReviewItem(itemOverview, draftsByItem.get(itemOverview.item().id())))
                .toList();
        return new ReviewView(overview.batch().id(), items);
    }

    public ReviewItemView analyzeItem(UUID ownerAccountId, String batchIdText, String itemIdText) {
        UUID batchId = BulkImportService.pathId(batchIdText);
        UUID itemId = BulkImportService.pathId(itemIdText);
        Instant now = now();
        ItemOverview target = findItemOverview(ownerAccountId, batchId, itemId, now);
        BulkImportItem item = target.item();
        if (item.status() != BulkImportItemStatus.REVIEWABLE || item.photoUploadId().isEmpty()) {
            throw new BulkImportItemNotReadyException();
        }
        AiPhotoDraft draft = aiPhotoDraftService.analyzeForBulkItem(
                ownerAccountId, item.id(), item.photoUploadId().get());
        return toReviewItem(target, draft);
    }

    public ReviewItemView updateReview(UpdateBulkImportReviewCommand command) {
        UUID ownerAccountId = Objects.requireNonNull(command.ownerAccountId(), "ownerAccountId");
        // Validate any submitted vocabulary codes BEFORE any 404/DB lookup.
        List<GarmentFieldViolation> violations = new ArrayList<>();
        Optional<GarmentCategory> parsedCategory = optionalEnum(GarmentCategory.class, "category",
                command.category(), violations);
        Optional<GarmentSubtype> parsedSubtype = command.subtypePresent()
                ? optionalEnum(GarmentSubtype.class, "subtype", command.subtype(), violations) : Optional.empty();
        Optional<GarmentColor> parsedColor = optionalEnum(GarmentColor.class, "color", command.color(), violations);
        List<GarmentMaterial> parsedMaterials = command.materialsPresent()
                ? enumList(GarmentMaterial.class, "materials", command.materials(), violations) : List.of();
        Optional<GarmentPattern> parsedPattern = command.patternPresent()
                ? optionalEnum(GarmentPattern.class, "pattern", command.pattern(), violations) : Optional.empty();
        List<GarmentStyle> parsedStyles = command.stylesPresent()
                ? enumList(GarmentStyle.class, "styles", command.styles(), violations) : List.of();
        Optional<GarmentFit> parsedFit = command.fitPresent()
                ? optionalEnum(GarmentFit.class, "fit", command.fit(), violations) : Optional.empty();
        Optional<GarmentNeckline> parsedNeckline = command.necklinePresent()
                ? optionalEnum(GarmentNeckline.class, "neckline", command.neckline(), violations) : Optional.empty();
        Optional<GarmentSleeveLength> parsedSleeveLength = command.sleeveLengthPresent()
                ? optionalEnum(GarmentSleeveLength.class, "sleeveLength", command.sleeveLength(), violations)
                : Optional.empty();
        Optional<GarmentLength> parsedLength = command.lengthPresent()
                ? optionalEnum(GarmentLength.class, "length", command.length(), violations) : Optional.empty();
        Optional<GarmentSilhouette> parsedSilhouette = command.silhouettePresent()
                ? optionalEnum(GarmentSilhouette.class, "silhouette", command.silhouette(), violations)
                : Optional.empty();
        BulkImportService.rejectIfAny(violations);

        UUID batchId = BulkImportService.pathId(command.batchId());
        UUID itemId = BulkImportService.pathId(command.itemId());
        Instant now = now();

        ItemOverview target = findItemOverview(ownerAccountId, batchId, itemId, now);
        AiPhotoDraft existing = draftRepository.findLatestByBulkImportItem(ownerAccountId, itemId)
                .orElseThrow(AiPhotoDraftNotFoundException::new);

        GarmentCategory category = parsedCategory.orElse(existing.proposedCategory());
        Optional<GarmentSubtype> subtype = command.subtypePresent() ? parsedSubtype : existing.proposedSubtype();
        if (subtype.isPresent() && subtype.get().category() != category) {
            if (command.subtypePresent()) {
                throw new GarmentValidationException(List.of(
                        new GarmentFieldViolation("subtype", GarmentValueProblem.NOT_APPLICABLE)));
            }
            subtype = Optional.empty();
        }
        GarmentColor color = parsedColor.orElse(existing.proposedColor());
        List<GarmentMaterial> materials = command.materialsPresent() ? parsedMaterials : existing.proposedMaterials();
        Optional<GarmentPattern> pattern = command.patternPresent() ? parsedPattern : existing.proposedPattern();
        List<GarmentStyle> styles = command.stylesPresent() ? parsedStyles : existing.proposedStyles();

        Optional<GarmentFit> fit = command.fitPresent() ? parsedFit : existing.proposedFit();
        Optional<GarmentNeckline> neckline = command.necklinePresent() ? parsedNeckline : existing.proposedNeckline();
        Optional<GarmentSleeveLength> sleeveLength = command.sleeveLengthPresent()
                ? parsedSleeveLength : existing.proposedSleeveLength();
        Optional<GarmentLength> length = command.lengthPresent() ? parsedLength : existing.proposedLength();
        Optional<GarmentSilhouette> silhouette = command.silhouettePresent()
                ? parsedSilhouette : existing.proposedSilhouette();

        // Enforce category applicability on updated attributes.
        List<GarmentFieldViolation> applicability = new ArrayList<>();
        fit = checkApplicable(category, CategorySpecificProperty.FIT, "fit", fit, command.fitPresent(), applicability);
        neckline = checkApplicable(category, CategorySpecificProperty.NECKLINE, "neckline",
                neckline, command.necklinePresent(), applicability);
        sleeveLength = checkApplicable(category, CategorySpecificProperty.SLEEVE_LENGTH, "sleeveLength",
                sleeveLength, command.sleeveLengthPresent(), applicability);
        length = checkApplicable(category, CategorySpecificProperty.LENGTH, "length",
                length, command.lengthPresent(), applicability);
        if (length.isPresent() && length.get().category() != category) {
            if (command.lengthPresent()) {
                applicability.add(new GarmentFieldViolation("length", GarmentValueProblem.NOT_APPLICABLE));
            } else {
                length = Optional.empty();
            }
        }
        silhouette = checkApplicable(category, CategorySpecificProperty.SILHOUETTE, "silhouette",
                silhouette, command.silhouettePresent(), applicability);
        BulkImportService.rejectIfAny(applicability);

        boolean selected = command.selected() != null ? command.selected() : existing.selected();
        List<String> tags = new ArrayList<>();
        tags.add(color.label());
        tags.add(subtype.map(GarmentSubtype::label).orElse(category.label()));
        pattern.ifPresent(p -> tags.add(p.label()));
        styles.stream().findFirst().ifPresent(s -> tags.add(s.label()));
        String materialSummary = materials.isEmpty()
                ? pattern.map(p -> "Pattern: " + p.label()).orElse("No material selected")
                : "Likely " + materials.getFirst().label()
                        + pattern.map(p -> " · " + p.label()).orElse("");

        AiPhotoDraft updated = new AiPhotoDraft(
                existing.id(),
                existing.ownerAccountId(),
                existing.photoUploadId(),
                existing.bulkImportItemId(),
                existing.status(),
                existing.flagLabel(),
                existing.matchConfidence(),
                category,
                subtype,
                color,
                materials,
                pattern,
                styles,
                fit,
                neckline,
                sleeveLength,
                length,
                silhouette,
                tags,
                materialSummary,
                selected,
                existing.createdAt(),
                now);
        draftRepository.update(updated);
        return toReviewItem(target, updated);
    }

    private ItemOverview findItemOverview(UUID ownerAccountId, UUID batchId, UUID itemId, Instant now) {
        BatchOverview overview = wardrobeTransactions.inReadOnlySnapshot(
                () -> bulkImportRepository.findOverview(ownerAccountId, batchId, now))
                .orElseThrow(BulkImportNotFoundException::new);
        return overview.items().stream()
                .filter(entry -> entry.item().id().equals(itemId))
                .findFirst()
                .orElseThrow(BulkImportNotFoundException::new);
    }

    private Map<UUID, AiPhotoDraft> latestDrafts(UUID ownerAccountId, List<ItemOverview> items) {
        List<UUID> itemIds = items.stream().map(entry -> entry.item().id()).toList();
        Map<UUID, AiPhotoDraft> byItem = new LinkedHashMap<>();
        for (AiPhotoDraft draft : draftRepository.findLatestByBulkImportItems(ownerAccountId, itemIds)) {
            draft.bulkImportItemId().ifPresent(id -> byItem.putIfAbsent(id, draft));
        }
        return byItem;
    }

    private static ReviewItemView toReviewItem(ItemOverview itemOverview, AiPhotoDraft draft) {
        BulkImportItem item = itemOverview.item();
        if (draft == null) {
            return new ReviewItemView(
                    item.id(),
                    item.queuePosition(),
                    item.photoUploadId(),
                    item.status(),
                    item.revision(),
                    false,
                    item.status() == BulkImportItemStatus.ACCEPTED ? "ACCEPTED" : "PENDING",
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty());
        }
        return new ReviewItemView(
                item.id(),
                item.queuePosition(),
                item.photoUploadId(),
                item.status(),
                item.revision(),
                draft.selected(),
                draft.status().name(),
                draft.flagLabel(),
                Optional.of(draft.matchConfidence()),
                Optional.of(draft));
    }

    private static <E extends Enum<E> & ControlledValue> Optional<E> optionalEnum(
            Class<E> type, String field, String code, List<GarmentFieldViolation> violations) {
        if (code == null || code.isBlank()) {
            return Optional.empty();
        }
        Optional<E> value = ControlledValue.fromCode(type, code);
        if (value.isEmpty()) {
            violations.add(new GarmentFieldViolation(field, GarmentValueProblem.UNSUPPORTED_VALUE));
        }
        return value;
    }

    private static <E extends Enum<E> & ControlledValue> List<E> enumList(
            Class<E> type, String field, List<String> codes, List<GarmentFieldViolation> violations) {
        if (codes == null || codes.isEmpty()) {
            return List.of();
        }
        List<E> result = new ArrayList<>();
        for (String code : codes) {
            Optional<E> value = ControlledValue.fromCode(type, code);
            if (value.isEmpty()) {
                violations.add(new GarmentFieldViolation(field, GarmentValueProblem.UNSUPPORTED_VALUE));
            } else if (!result.contains(value.get())) {
                result.add(value.get());
            }
        }
        return result;
    }

    private static <T> Optional<T> checkApplicable(GarmentCategory category, CategorySpecificProperty property,
                                                   String field, Optional<T> value, boolean explicitlySet,
                                                   List<GarmentFieldViolation> violations) {
        if (value.isEmpty() || category.accepts(property)) {
            return value;
        }
        if (explicitlySet) {
            violations.add(new GarmentFieldViolation(field, GarmentValueProblem.NOT_APPLICABLE));
        }
        return Optional.empty();
    }

    private Instant now() {
        return clock.instant().truncatedTo(ChronoUnit.MICROS);
    }
}
