package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubAnnouncementBuilder {

    private String announcement;
    private Instant expiresAt;
    private Boolean userDismissible;

    private GitHubAnnouncementBuilder() {}

    public static GitHubAnnouncementBuilder builder() {
        return new GitHubAnnouncementBuilder();
    }

    public static GitHubAnnouncementBuilder builder(final GitHubAnnouncement from) {
        return new GitHubAnnouncementBuilder()
                .announcement(from.announcement())
                .expiresAt(from.expiresAt())
                .userDismissible(from.userDismissible());
    }

    public GitHubAnnouncementBuilder announcement(final String announcement) {
        this.announcement = announcement;
        return this;
    }

    public GitHubAnnouncementBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubAnnouncementBuilder userDismissible(final Boolean userDismissible) {
        this.userDismissible = userDismissible;
        return this;
    }

    public GitHubAnnouncement build() {
        return new GitHubAnnouncement(announcement, expiresAt, userDismissible);
    }
}
