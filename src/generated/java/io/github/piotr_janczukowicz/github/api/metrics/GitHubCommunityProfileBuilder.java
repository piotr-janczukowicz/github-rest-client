package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCommunityProfileBuilder {

    private int healthPercentage;
    private String description;
    private String documentation;
    private GitHubCommunityProfileFiles files;
    private Instant updatedAt;
    private Boolean contentReportsEnabled;

    private GitHubCommunityProfileBuilder() {}

    public static GitHubCommunityProfileBuilder builder() {
        return new GitHubCommunityProfileBuilder();
    }

    public static GitHubCommunityProfileBuilder builder(final GitHubCommunityProfile from) {
        return new GitHubCommunityProfileBuilder()
                .healthPercentage(from.healthPercentage())
                .description(from.description())
                .documentation(from.documentation())
                .files(from.files())
                .updatedAt(from.updatedAt())
                .contentReportsEnabled(from.contentReportsEnabled());
    }

    public GitHubCommunityProfileBuilder healthPercentage(final int healthPercentage) {
        this.healthPercentage = healthPercentage;
        return this;
    }

    public GitHubCommunityProfileBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCommunityProfileBuilder documentation(final String documentation) {
        this.documentation = documentation;
        return this;
    }

    public GitHubCommunityProfileBuilder files(final GitHubCommunityProfileFiles files) {
        this.files = files;
        return this;
    }

    public GitHubCommunityProfileBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCommunityProfileBuilder contentReportsEnabled(final Boolean contentReportsEnabled) {
        this.contentReportsEnabled = contentReportsEnabled;
        return this;
    }

    public GitHubCommunityProfile build() {
        return new GitHubCommunityProfile(healthPercentage, description, documentation, files, updatedAt, contentReportsEnabled);
    }
}
