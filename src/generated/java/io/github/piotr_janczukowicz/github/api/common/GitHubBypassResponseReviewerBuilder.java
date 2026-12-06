package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBypassResponseReviewerBuilder {

    private Long actorId;
    private String actorName;

    private GitHubBypassResponseReviewerBuilder() {}

    public static GitHubBypassResponseReviewerBuilder builder() {
        return new GitHubBypassResponseReviewerBuilder();
    }

    public static GitHubBypassResponseReviewerBuilder builder(final GitHubBypassResponseReviewer from) {
        return new GitHubBypassResponseReviewerBuilder()
                .actorId(from.actorId())
                .actorName(from.actorName());
    }

    public GitHubBypassResponseReviewerBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubBypassResponseReviewerBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubBypassResponseReviewer build() {
        return new GitHubBypassResponseReviewer(actorId, actorName);
    }
}
