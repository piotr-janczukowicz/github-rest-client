package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDelegatedBypassReviewerBuilder {

    private long reviewerId;
    private GitHubSecretScanningBypassReviewerType reviewerType;
    private GitHubSecretScanningDelegatedBypassMode mode;

    private GitHubSecretScanningDelegatedBypassReviewerBuilder() {}

    public static GitHubSecretScanningDelegatedBypassReviewerBuilder builder() {
        return new GitHubSecretScanningDelegatedBypassReviewerBuilder();
    }

    public static GitHubSecretScanningDelegatedBypassReviewerBuilder builder(final GitHubSecretScanningDelegatedBypassReviewer from) {
        return new GitHubSecretScanningDelegatedBypassReviewerBuilder()
                .reviewerId(from.reviewerId())
                .reviewerType(from.reviewerType())
                .mode(from.mode());
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder reviewerId(final long reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder reviewerType(final GitHubSecretScanningBypassReviewerType reviewerType) {
        this.reviewerType = reviewerType;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder mode(final GitHubSecretScanningDelegatedBypassMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewer build() {
        return new GitHubSecretScanningDelegatedBypassReviewer(reviewerId, reviewerType, mode);
    }
}
