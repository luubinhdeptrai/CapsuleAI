package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.TraitView;

public record WardrobeTraitResponse(String id, String value, String label) {

    static WardrobeTraitResponse from(TraitView v) {
        return new WardrobeTraitResponse(v.id(), v.value(), v.label());
    }
}
