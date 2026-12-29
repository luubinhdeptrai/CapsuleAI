package com.capsuleai.wardrobe.application.ports;

import com.capsuleai.wardrobe.domain.PhotoUpload;

/**
 * Outbound port that analyzes a staged garment photo and produces unconfirmed property proposals.
 * Must be called OUTSIDE any database transaction because implementations read from object storage.
 */
public interface GarmentPhotoAnalyzer {

    PhotoAnalysisResult analyze(PhotoUpload photoUpload);
}
