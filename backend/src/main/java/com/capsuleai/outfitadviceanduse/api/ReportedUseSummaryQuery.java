package com.capsuleai.outfitadviceanduse.api;

import java.util.UUID;

/** Published Outfit Advice and Use query: read reported wear counts, dates, and streak for an account. */
public interface ReportedUseSummaryQuery {

    ReportedUseSummary findSummary(UUID accountId);
}
