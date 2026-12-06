package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationPullRequestReviewBuilder {

    private String pullRequestReviewUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationPullRequestReviewBuilder() {}

    public static GitHubSecretScanningLocationPullRequestReviewBuilder builder() {
        return new GitHubSecretScanningLocationPullRequestReviewBuilder();
    }

    public static GitHubSecretScanningLocationPullRequestReviewBuilder builder(final GitHubSecretScanningLocationPullRequestReview from) {
        return new GitHubSecretScanningLocationPullRequestReviewBuilder()
                .pullRequestReviewUrl(from.pullRequestReviewUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationPullRequestReviewBuilder pullRequestReviewUrl(final String pullRequestReviewUrl) {
        this.pullRequestReviewUrl = pullRequestReviewUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestReviewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestReview build() {
        return new GitHubSecretScanningLocationPullRequestReview(pullRequestReviewUrl, htmlUrl);
    }
}
