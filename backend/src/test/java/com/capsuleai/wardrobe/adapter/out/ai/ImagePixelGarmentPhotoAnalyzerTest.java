package com.capsuleai.wardrobe.adapter.out.ai;

import com.capsuleai.wardrobe.application.ports.PhotoAnalysisResult;
import com.capsuleai.wardrobe.application.ports.PhotoStorage;
import com.capsuleai.wardrobe.application.ports.StoredPhoto;
import com.capsuleai.wardrobe.domain.AiDraftStatus;
import com.capsuleai.wardrobe.domain.GarmentCategory;
import com.capsuleai.wardrobe.domain.GarmentColor;
import com.capsuleai.wardrobe.domain.GarmentPattern;
import com.capsuleai.wardrobe.domain.PhotoUpload;
import com.capsuleai.wardrobe.domain.PhotoUploadStatus;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ImagePixelGarmentPhotoAnalyzerTest {

    @Test
    void classifiesSolidNavyTopFromSquareImage() throws Exception {
        byte[] bytes = encodeSolid(600, 600, new Color(25, 40, 85));
        ImagePixelGarmentPhotoAnalyzer analyzer = new ImagePixelGarmentPhotoAnalyzer(fixedStorage(bytes));

        PhotoAnalysisResult result = analyzer.analyze(sampleUpload());
        assertThat(result.status()).isEqualTo(AiDraftStatus.READY);
        assertThat(result.proposedCategory()).isEqualTo(GarmentCategory.TOPS);
        assertThat(result.proposedColor()).isEqualTo(GarmentColor.NAVY);
        assertThat(result.proposedPattern()).contains(GarmentPattern.SOLID);
        assertThat(result.proposedFit()).isPresent();
        assertThat(result.proposedSilhouette()).isEmpty();
    }

    @Test
    void classifiesPantsAndRespectsCategorySpecificApplicability() throws Exception {
        byte[] bytes = encodeSolid(520, 780, new Color(200, 35, 40));
        ImagePixelGarmentPhotoAnalyzer analyzer = new ImagePixelGarmentPhotoAnalyzer(fixedStorage(bytes));

        PhotoAnalysisResult result = analyzer.analyze(sampleUpload());
        assertThat(result.proposedCategory()).isEqualTo(GarmentCategory.PANTS);
        assertThat(result.proposedColor()).isEqualTo(GarmentColor.RED);
        assertThat(result.proposedLength()).isPresent();
        assertThat(result.proposedSilhouette()).isPresent();
        assertThat(result.proposedFit()).isEmpty();
        assertThat(result.proposedNeckline()).isEmpty();
        assertThat(result.proposedSleeveLength()).isEmpty();
    }

    @Test
    void returnsFailedDraftWhenStorageObjectIsMissing() {
        PhotoStorage empty = new PhotoStorage() {
            @Override
            public void store(String objectKey, byte[] content, String contentType) {
            }

            @Override
            public Optional<StoredPhoto> open(String objectKey) {
                return Optional.empty();
            }

            @Override
            public void delete(String objectKey) {
            }
        };
        ImagePixelGarmentPhotoAnalyzer analyzer = new ImagePixelGarmentPhotoAnalyzer(empty);
        PhotoAnalysisResult result = analyzer.analyze(sampleUpload());
        assertThat(result.status()).isEqualTo(AiDraftStatus.FAILED);
    }

    private static PhotoStorage fixedStorage(byte[] bytes) {
        return new PhotoStorage() {
            @Override
            public void store(String objectKey, byte[] content, String contentType) {
            }

            @Override
            public Optional<StoredPhoto> open(String objectKey) {
                return Optional.of(new StoredPhoto(new ByteArrayInputStream(bytes), bytes.length, "image/jpeg"));
            }

            @Override
            public void delete(String objectKey) {
            }
        };
    }

    private static PhotoUpload sampleUpload() {
        UUID id = UUID.randomUUID();
        return new PhotoUpload(id, UUID.randomUUID(), UUID.randomUUID(), "a".repeat(64),
                PhotoUpload.objectKeyFor(id), PhotoUploadStatus.READY, "image/jpeg", 600, 600,
                Instant.parse("2026-11-01T10:00:00Z"), Instant.parse("2026-11-02T10:00:00Z"), null);
    }

    private static byte[] encodeSolid(int width, int height, Color color) throws Exception {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        try {
            graphics.setColor(color);
            graphics.fillRect(0, 0, width, height);
        } finally {
            graphics.dispose();
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "jpeg", out);
        return out.toByteArray();
    }
}
