package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewBypassRequestResultBuilder {

    private Long bypassReviewId;

    private GitHubReviewBypassRequestResultBuilder() {}

    public static GitHubReviewBypassRequestResultBuilder builder() {
        return new GitHubReviewBypassRequestResultBuilder();
    }

    public static GitHubReviewBypassRequestResultBuilder builder(final GitHubReviewBypassRequestResult from) {
        return new GitHubReviewBypassRequestResultBuilder()
                .bypassReviewId(from.bypassReviewId());
    }

    public GitHubReviewBypassRequestResultBuilder bypassReviewId(final Long bypassReviewId) {
        this.bypassReviewId = bypassReviewId;
        return this;
    }

    public GitHubReviewBypassRequestResult build() {
        return new GitHubReviewBypassRequestResult(bypassReviewId);
    }
}
