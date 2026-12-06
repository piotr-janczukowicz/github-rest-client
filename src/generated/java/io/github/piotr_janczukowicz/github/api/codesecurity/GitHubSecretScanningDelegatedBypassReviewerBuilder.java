package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningDelegatedBypassReviewerBuilder {

    private long reviewerId;
    private GitHubBypassReviewerType reviewerType;
    private GitHubBypassMode mode;
    private Long securityConfigurationId;

    private GitHubSecretScanningDelegatedBypassReviewerBuilder() {}

    public static GitHubSecretScanningDelegatedBypassReviewerBuilder builder() {
        return new GitHubSecretScanningDelegatedBypassReviewerBuilder();
    }

    public static GitHubSecretScanningDelegatedBypassReviewerBuilder builder(final GitHubSecretScanningDelegatedBypassReviewer from) {
        return new GitHubSecretScanningDelegatedBypassReviewerBuilder()
                .reviewerId(from.reviewerId())
                .reviewerType(from.reviewerType())
                .mode(from.mode())
                .securityConfigurationId(from.securityConfigurationId());
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder reviewerId(final long reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder reviewerType(final GitHubBypassReviewerType reviewerType) {
        this.reviewerType = reviewerType;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder mode(final GitHubBypassMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewerBuilder securityConfigurationId(final Long securityConfigurationId) {
        this.securityConfigurationId = securityConfigurationId;
        return this;
    }

    public GitHubSecretScanningDelegatedBypassReviewer build() {
        return new GitHubSecretScanningDelegatedBypassReviewer(reviewerId, reviewerType, mode, securityConfigurationId);
    }
}
