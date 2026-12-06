package io.github.piotr_janczukowicz.github.api.announcementbanners;

import java.time.Instant;

public final class AnnouncementBannersCatalogFixtures {

    private AnnouncementBannersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAnnouncementBanner announcementBanner() {
        return GitHubAnnouncementBannerBuilder.builder()
                .announcement("Very **important** announcement about _something_.")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userDismissible(true)
                .build();
    }
}
