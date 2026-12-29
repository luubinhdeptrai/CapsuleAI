package com.capsuleai.wardrobe.application;

import com.capsuleai.wardrobe.application.ports.GarmentPhotoAttachmentRepository;
import com.capsuleai.wardrobe.application.ports.PhotoUploadRepository;
import com.capsuleai.wardrobe.application.ports.WardrobeTransactions;
import com.capsuleai.wardrobe.domain.Garment;
import com.capsuleai.wardrobe.domain.GarmentValueProblem;
import com.capsuleai.wardrobe.domain.PhotoUpload;
import com.capsuleai.wardrobe.domain.PhotoUploadStatus;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Replaces an existing garment's photo (or attaches one if none exists) under the reviewed revision.
 * The old photo upload transitions from ATTACHED to DISCARDED so the existing cleanup job purges its
 * object from storage. Required fields are validated BEFORE any database lookup.
 */
public final class ReplaceGarmentPhotoService {

    static final String PHOTO_UPLOAD_ID_FIELD = "photoUploadId";
    static final String EXPECTED_REVISION_FIELD = "expectedRevision";
    static final String CONFIRMED_FIELD = "confirmed";

    private static final Pattern CANONICAL_UUID =
            Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");
    private static final Pattern REVISION_TOKEN = Pattern.compile("[1-9][0-9]{0,17}");

    private record ValidatedRequest(UUID photoUploadId, long expectedRevision) {
    }

    private final GarmentPhotoAttachmentRepository garmentPhotoAttachmentRepository;
    private final PhotoUploadRepository photoUploadRepository;
    private final WardrobeTransactions wardrobeTransactions;
    private final Clock clock;

    public ReplaceGarmentPhotoService(GarmentPhotoAttachmentRepository garmentPhotoAttachmentRepository,
                                      PhotoUploadRepository photoUploadRepository,
                                      WardrobeTransactions wardrobeTransactions,
                                      Clock clock) {
        this.garmentPhotoAttachmentRepository =
                Objects.requireNonNull(garmentPhotoAttachmentRepository, "garmentPhotoAttachmentRepository");
        this.photoUploadRepository = Objects.requireNonNull(photoUploadRepository, "photoUploadRepository");
        this.wardrobeTransactions = Objects.requireNonNull(wardrobeTransactions, "wardrobeTransactions");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public GarmentPhotoAttachment replace(ReplaceGarmentPhotoCommand command) {
        UUID ownerAccountId = Objects.requireNonNull(command.ownerAccountId(), "ownerAccountId");
        ValidatedRequest validated = validate(command);
        UUID garmentId = parseGarmentId(command.garmentId());
        Instant now = clock.instant().truncatedTo(ChronoUnit.MICROS);

        return wardrobeTransactions.inTransaction(() -> {
            Garment garment = garmentPhotoAttachmentRepository.lockOwnedGarment(ownerAccountId, garmentId)
                    .orElseThrow(GarmentNotFoundException::new);
            if (!garment.isCurrent()) {
                throw new GarmentNoLongerCurrentException();
            }
            PhotoUpload replacement = photoUploadRepository.lockOwned(ownerAccountId, validated.photoUploadId())
                    .orElseThrow(PhotoUploadNotFoundException::new);
            if (replacement.status() == PhotoUploadStatus.ATTACHED && garmentId.equals(replacement.garmentId())) {
                return new GarmentPhotoAttachment(garment, false);
            }
            if (garment.revision() != validated.expectedRevision()) {
                throw new GarmentRevisionConflictException();
            }
            if (!replacement.isUsableAt(now)) {
                throw new PhotoUploadNotUsableException();
            }
            if (garment.photo().isPresent()) {
                UUID previousPhotoId = garment.photo().get().photoUploadId();
                if (!photoUploadRepository.detachAndDiscard(previousPhotoId, garmentId, now)) {
                    throw new IllegalStateException("The garment's current photo could not be detached");
                }
            }
            if (!photoUploadRepository.attach(replacement.id(), garmentId, now)) {
                throw new IllegalStateException("A locked READY photo could not be attached");
            }
            if (!garmentPhotoAttachmentRepository.advanceRevisionIfCurrentAt(ownerAccountId, garmentId,
                    validated.expectedRevision())) {
                throw new IllegalStateException("A locked current garment could not be revised");
            }
            return new GarmentPhotoAttachment(garment.withReplacedPhoto(replacement.asGarmentPhoto()), true);
        });
    }

    private static ValidatedRequest validate(ReplaceGarmentPhotoCommand command) {
        List<GarmentFieldViolation> violations = new ArrayList<>();
        UUID photoUploadId = null;
        String photoText = command.photoUploadId();
        if (photoText == null || photoText.isBlank()) {
            violations.add(new GarmentFieldViolation(PHOTO_UPLOAD_ID_FIELD, GarmentValueProblem.REQUIRED));
        } else if (!CANONICAL_UUID.matcher(photoText).matches()) {
            violations.add(new GarmentFieldViolation(PHOTO_UPLOAD_ID_FIELD, GarmentValueProblem.INVALID_FORMAT));
        } else {
            photoUploadId = UUID.fromString(photoText);
        }
        long expectedRevision = 0;
        String revisionText = command.expectedRevision();
        if (revisionText == null || revisionText.isBlank()) {
            violations.add(new GarmentFieldViolation(EXPECTED_REVISION_FIELD, GarmentValueProblem.REQUIRED));
        } else if (!REVISION_TOKEN.matcher(revisionText).matches()) {
            violations.add(new GarmentFieldViolation(EXPECTED_REVISION_FIELD, GarmentValueProblem.INVALID_FORMAT));
        } else {
            expectedRevision = Long.parseLong(revisionText);
        }
        if (command.confirmed() == null) {
            violations.add(new GarmentFieldViolation(CONFIRMED_FIELD, GarmentValueProblem.REQUIRED));
        } else if (!command.confirmed()) {
            violations.add(new GarmentFieldViolation(CONFIRMED_FIELD, GarmentValueProblem.NOT_CONFIRMED));
        }
        if (!violations.isEmpty()) {
            throw new GarmentValidationException(violations);
        }
        return new ValidatedRequest(photoUploadId, expectedRevision);
    }

    private static UUID parseGarmentId(String garmentId) {
        if (garmentId == null || !CANONICAL_UUID.matcher(garmentId).matches()) {
            throw new GarmentNotFoundException();
        }
        return UUID.fromString(garmentId);
    }
}
