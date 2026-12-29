package com.capsuleai.wardrobeintelligence.adapter.in.web;

import com.capsuleai.wardrobeintelligence.application.InsightsViews.AboutRowView;

public record InsightAboutRowResponse(String id, String icon, String title, String subtitle) {

    static InsightAboutRowResponse from(AboutRowView v) {
        return new InsightAboutRowResponse(v.id(), v.icon(), v.title(), v.subtitle());
    }
}
