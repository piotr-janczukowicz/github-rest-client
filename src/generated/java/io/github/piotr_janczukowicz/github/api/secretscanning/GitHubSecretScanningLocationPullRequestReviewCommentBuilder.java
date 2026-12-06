package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationPullRequestReviewCommentBuilder {

    private String pullRequestReviewCommentUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationPullRequestReviewCommentBuilder() {}

    public static GitHubSecretScanningLocationPullRequestReviewCommentBuilder builder() {
        return new GitHubSecretScanningLocationPullRequestReviewCommentBuilder();
    }

    public static GitHubSecretScanningLocationPullRequestReviewCommentBuilder builder(final GitHubSecretScanningLocationPullRequestReviewComment from) {
        return new GitHubSecretScanningLocationPullRequestReviewCommentBuilder()
                .pullRequestReviewCommentUrl(from.pullRequestReviewCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationPullRequestReviewCommentBuilder pullRequestReviewCommentUrl(final String pullRequestReviewCommentUrl) {
        this.pullRequestReviewCommentUrl = pullRequestReviewCommentUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestReviewCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestReviewComment build() {
        return new GitHubSecretScanningLocationPullRequestReviewComment(pullRequestReviewCommentUrl, htmlUrl);
    }
}
