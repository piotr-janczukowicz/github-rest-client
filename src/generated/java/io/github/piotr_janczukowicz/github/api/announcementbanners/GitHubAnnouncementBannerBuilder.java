package io.github.piotr_janczukowicz.github.api.announcementbanners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubAnnouncementBannerBuilder {

    private String announcement;
    private Instant expiresAt;
    private Boolean userDismissible;

    private GitHubAnnouncementBannerBuilder() {}

    public static GitHubAnnouncementBannerBuilder builder() {
        return new GitHubAnnouncementBannerBuilder();
    }

    public static GitHubAnnouncementBannerBuilder builder(final GitHubAnnouncementBanner from) {
        return new GitHubAnnouncementBannerBuilder()
                .announcement(from.announcement())
                .expiresAt(from.expiresAt())
                .userDismissible(from.userDismissible());
    }

    public GitHubAnnouncementBannerBuilder announcement(final String announcement) {
        this.announcement = announcement;
        return this;
    }

    public GitHubAnnouncementBannerBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubAnnouncementBannerBuilder userDismissible(final Boolean userDismissible) {
        this.userDismissible = userDismissible;
        return this;
    }

    public GitHubAnnouncementBanner build() {
        return new GitHubAnnouncementBanner(announcement, expiresAt, userDismissible);
    }
}
