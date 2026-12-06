package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDismissalRequestResponseReviewerBuilder {

    private Long actorId;
    private String actorName;

    private GitHubDismissalRequestResponseReviewerBuilder() {}

    public static GitHubDismissalRequestResponseReviewerBuilder builder() {
        return new GitHubDismissalRequestResponseReviewerBuilder();
    }

    public static GitHubDismissalRequestResponseReviewerBuilder builder(final GitHubDismissalRequestResponseReviewer from) {
        return new GitHubDismissalRequestResponseReviewerBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubDismissalRequestResponseReviewerBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubDismissalRequestResponseReviewerBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubDismissalRequestResponseReviewer build() {
        return new GitHubDismissalRequestResponseReviewer(actorId, actorName);
    }
}
