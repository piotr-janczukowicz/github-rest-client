package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDelegatedBypassReviewerInputBuilder {

    private long reviewerId;
    private GitHubBypassReviewerType reviewerType;
    private GitHubBypassMode mode;

    private GitHubSecretScanningDelegatedBypassReviewerInputBuilder() {}

    public static GitHubSecretScanningDelegatedBypassReviewerInputBuilder builder() {
        return new GitHubSecretScanningDelegatedBypassReviewerInputBuilder();
    }

    public static GitHubSecretScanningDelegatedBypassReviewerInputBuilder builder(final GitHubSecretScanningDelegatedBypassReviewerInput from) {
        return new GitHubSecretScanningDelegatedBypassReviewerInputBuilder()
                .reviewerId(from.reviewerId())
                .reviewerType(from.reviewerType())
                .mode(from.mode());
    }

    public GitHubSecretScanningDelegatedBypassReviewerInputBuilder reviewerId(final long reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerInputBuilder reviewerType(final GitHubBypassReviewerType reviewerType) {
        this.reviewerType = reviewerType;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerInputBuilder mode(final GitHubBypassMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerInput build() {
        return new GitHubSecretScanningDelegatedBypassReviewerInput(reviewerId, reviewerType, mode);
    }
}
