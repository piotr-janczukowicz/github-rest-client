package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.github.api.common.GitHubPendingDeploymentReviewer;

@Generated
public final class GitHubPendingDeploymentReviewerEntryBuilder {

    private GitHubDeploymentReviewerType type;
    private GitHubPendingDeploymentReviewer reviewer;

    private GitHubPendingDeploymentReviewerEntryBuilder() {}

    public static GitHubPendingDeploymentReviewerEntryBuilder builder() {
        return new GitHubPendingDeploymentReviewerEntryBuilder();
    }

    public static GitHubPendingDeploymentReviewerEntryBuilder builder(final GitHubPendingDeploymentReviewerEntry from) {
        return new GitHubPendingDeploymentReviewerEntryBuilder()
                .type(from.type())
                .reviewer(from.reviewer());
    }

    public GitHubPendingDeploymentReviewerEntryBuilder type(final GitHubDeploymentReviewerType type) {
        this.type = type;
        return this;
    }

    public GitHubPendingDeploymentReviewerEntryBuilder reviewer(final GitHubPendingDeploymentReviewer reviewer) {
        this.reviewer = reviewer;
        return this;
    }

    public GitHubPendingDeploymentReviewerEntry build() {
        return new GitHubPendingDeploymentReviewerEntry(type, reviewer);
    }
}
