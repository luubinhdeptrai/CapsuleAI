package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.application.ports.AiPhotoDraftRepository;
import com.capsuleai.wardrobe.application.ports.GarmentPhotoAnalyzer;
import com.capsuleai.wardrobe.application.ports.PhotoAnalysisResult;
import com.capsuleai.wardrobe.application.ports.PhotoUploadRepository;
import com.capsuleai.wardrobe.domain.AiPhotoDraft;
import com.capsuleai.wardrobe.domain.GarmentValueProblem;
import com.capsuleai.wardrobe.domain.PhotoUpload;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Orchestrates AI photo analysis and draft persistence. Never creates garment ownership; drafts remain
 * unconfirmed until the owner explicitly confirms a garment creation or bulk item acceptance.
 */
public final class AiPhotoDraftService {

    static final String PHOTO_UPLOAD_ID_FIELD = "photoUploadId";

    private static final Pattern CANONICAL_UUID =
            Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    private final AiPhotoDraftRepository draftRepository;
    private final PhotoUploadRepository photoUploadRepository;
    private final GarmentPhotoAnalyzer photoAnalyzer;
    private final Clock clock;

    public AiPhotoDraftService(AiPhotoDraftRepository draftRepository,
                               PhotoUploadRepository photoUploadRepository,
                               GarmentPhotoAnalyzer photoAnalyzer,
                               Clock clock) {
        this.draftRepository = Objects.requireNonNull(draftRepository, "draftRepository");
        this.photoUploadRepository = Objects.requireNonNull(photoUploadRepository, "photoUploadRepository");
        this.photoAnalyzer = Objects.requireNonNull(photoAnalyzer, "photoAnalyzer");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Creates an AI draft from a staged READY photo upload. Validates {@code photoUploadId} before lookup. */
    public AiPhotoDraft createDraft(UUID ownerAccountId, String photoUploadIdText) {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        UUID photoUploadId = requirePhotoUploadId(photoUploadIdText);
        Instant now = now();
        PhotoUpload upload = photoUploadRepository.findOwned(ownerAccountId, photoUploadId)
                .orElseThrow(PhotoUploadNotFoundException::new);
        if (!upload.isUsableAt(now)) {
            throw new PhotoUploadNotUsableException();
        }
        // Analyzer reads from object storage — MUST stay outside any database transaction.
        PhotoAnalysisResult analysis = photoAnalyzer.analyze(upload);
        AiPhotoDraft draft = toDraft(ownerAccountId, upload.id(), Optional.empty(), analysis, now);
        draftRepository.save(draft);
        return draft;
    }

    /** Analyzes a linked photo for a bulk import item and persists a new draft. Must run outside DB transactions. */
    public AiPhotoDraft analyzeForBulkItem(UUID ownerAccountId, UUID bulkImportItemId, UUID photoUploadId) {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        Objects.requireNonNull(bulkImportItemId, "bulkImportItemId");
        Objects.requireNonNull(photoUploadId, "photoUploadId");
        Instant now = now();
        PhotoUpload upload = photoUploadRepository.findOwned(ownerAccountId, photoUploadId)
                .orElseThrow(PhotoUploadNotFoundException::new);
        if (!upload.isUsableAt(now)) {
            throw new PhotoUploadNotUsableException();
        }
        PhotoAnalysisResult analysis = photoAnalyzer.analyze(upload);
        AiPhotoDraft draft = toDraft(ownerAccountId, upload.id(), Optional.of(bulkImportItemId), analysis, now);
        draftRepository.save(draft);
        return draft;
    }

    public AiPhotoDraft getLatest(UUID ownerAccountId) {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        return draftRepository.findLatestOwned(ownerAccountId)
                .orElseThrow(AiPhotoDraftNotFoundException::new);
    }

    public AiPhotoDraft getById(UUID ownerAccountId, String draftIdText) {
        Objects.requireNonNull(ownerAccountId, "ownerAccountId");
        if (draftIdText == null || !CANONICAL_UUID.matcher(draftIdText).matches()) {
            throw new AiPhotoDraftNotFoundException();
        }
        return draftRepository.findOwned(ownerAccountId, UUID.fromString(draftIdText))
                .orElseThrow(AiPhotoDraftNotFoundException::new);
    }

    private static AiPhotoDraft toDraft(UUID ownerAccountId, UUID photoUploadId, Optional<UUID> bulkImportItemId,
                                        PhotoAnalysisResult analysis, Instant now) {
        return new AiPhotoDraft(
                UUID.randomUUID(),
                ownerAccountId,
                photoUploadId,
                bulkImportItemId,
                analysis.status(),
                analysis.flagLabel(),
                analysis.matchConfidence(),
                analysis.proposedCategory(),
                analysis.proposedSubtype(),
                analysis.proposedColor(),
                analysis.proposedMaterials(),
                analysis.proposedPattern(),
                analysis.proposedStyles(),
                analysis.proposedFit(),
                analysis.proposedNeckline(),
                analysis.proposedSleeveLength(),
                analysis.proposedLength(),
                analysis.proposedSilhouette(),
                analysis.detectedTags(),
                analysis.materialSummary(),
                analysis.status() != com.capsuleai.wardrobe.domain.AiDraftStatus.FAILED,
                now,
                now);
    }

    private static UUID requirePhotoUploadId(String photoUploadIdText) {
        if (photoUploadIdText == null || photoUploadIdText.isBlank()) {
            throw new GarmentValidationException(List.of(
                    new GarmentFieldViolation(PHOTO_UPLOAD_ID_FIELD, GarmentValueProblem.REQUIRED)));
        }
        if (!CANONICAL_UUID.matcher(photoUploadIdText).matches()) {
            throw new GarmentValidationException(List.of(
                    new GarmentFieldViolation(PHOTO_UPLOAD_ID_FIELD, GarmentValueProblem.INVALID_FORMAT)));
        }
        return UUID.fromString(photoUploadIdText);
    }

    private Instant now() {
        return clock.instant().truncatedTo(ChronoUnit.MICROS);
    }
}
