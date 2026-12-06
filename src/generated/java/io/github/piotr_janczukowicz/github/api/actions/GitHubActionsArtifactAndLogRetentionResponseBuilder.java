package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsArtifactAndLogRetentionResponseBuilder {

    private int days;
    private int maximumAllowedDays;

    private GitHubActionsArtifactAndLogRetentionResponseBuilder() {}

    public static GitHubActionsArtifactAndLogRetentionResponseBuilder builder() {
        return new GitHubActionsArtifactAndLogRetentionResponseBuilder();
    }

    public static GitHubActionsArtifactAndLogRetentionResponseBuilder builder(final GitHubActionsArtifactAndLogRetentionResponse from) {
        return new GitHubActionsArtifactAndLogRetentionResponseBuilder()
                .days(from.days())
                .maximumAllowedDays(from.maximumAllowedDays());
    }

    public GitHubActionsArtifactAndLogRetentionResponseBuilder days(final int days) {
        this.days = days;
        return this;
    }

    public GitHubActionsArtifactAndLogRetentionResponseBuilder maximumAllowedDays(final int maximumAllowedDays) {
        this.maximumAllowedDays = maximumAllowedDays;
        return this;
    }

    public GitHubActionsArtifactAndLogRetentionResponse build() {
        return new GitHubActionsArtifactAndLogRetentionResponse(days, maximumAllowedDays);
    }
}
