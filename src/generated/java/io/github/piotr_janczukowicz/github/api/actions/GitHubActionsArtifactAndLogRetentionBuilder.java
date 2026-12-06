package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsArtifactAndLogRetentionBuilder {

    private int days;

    private GitHubActionsArtifactAndLogRetentionBuilder() {}

    public static GitHubActionsArtifactAndLogRetentionBuilder builder() {
        return new GitHubActionsArtifactAndLogRetentionBuilder();
    }

    public static GitHubActionsArtifactAndLogRetentionBuilder builder(final GitHubActionsArtifactAndLogRetention from) {
        return new GitHubActionsArtifactAndLogRetentionBuilder()
                .days(from.days());
    }

    public GitHubActionsArtifactAndLogRetentionBuilder days(final int days) {
        this.days = days;
        return this;
    }

    public GitHubActionsArtifactAndLogRetention build() {
        return new GitHubActionsArtifactAndLogRetention(days);
    }
}
