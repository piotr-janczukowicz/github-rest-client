package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnvironmentReviewer;

@Generated
public final class GitHubEnvironmentReviewerEntryBuilder {

    private GitHubDeploymentReviewerType type;
    private GitHubEnvironmentReviewer reviewer;

    private GitHubEnvironmentReviewerEntryBuilder() {}

    public static GitHubEnvironmentReviewerEntryBuilder builder() {
        return new GitHubEnvironmentReviewerEntryBuilder();
    }

    public static GitHubEnvironmentReviewerEntryBuilder builder(final GitHubEnvironmentReviewerEntry from) {
        return new GitHubEnvironmentReviewerEntryBuilder()
                .type(from.type())
                .reviewer(from.reviewer());
    }

    public GitHubEnvironmentReviewerEntryBuilder type(final GitHubDeploymentReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubEnvironmentReviewerEntryBuilder reviewer(final GitHubEnvironmentReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubEnvironmentReviewerEntry build() {
        return new GitHubEnvironmentReviewerEntry(type, reviewer);
    }
}
