package com.capsuleai.outfitadviceanduse.application.ports;

import com.capsuleai.outfitadviceanduse.domain.TryOnPreview;

public interface TryOnPreviewRepository {

    void insert(TryOnPreview preview);
}
