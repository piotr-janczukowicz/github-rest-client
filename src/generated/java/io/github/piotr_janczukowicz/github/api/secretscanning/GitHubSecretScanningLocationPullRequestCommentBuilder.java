package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationPullRequestCommentBuilder {

    private String pullRequestCommentUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationPullRequestCommentBuilder() {}

    public static GitHubSecretScanningLocationPullRequestCommentBuilder builder() {
        return new GitHubSecretScanningLocationPullRequestCommentBuilder();
    }

    public static GitHubSecretScanningLocationPullRequestCommentBuilder builder(final GitHubSecretScanningLocationPullRequestComment from) {
        return new GitHubSecretScanningLocationPullRequestCommentBuilder()
                .pullRequestCommentUrl(from.pullRequestCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationPullRequestCommentBuilder pullRequestCommentUrl(final String pullRequestCommentUrl) {
        this.pullRequestCommentUrl = pullRequestCommentUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestComment build() {
        return new GitHubSecretScanningLocationPullRequestComment(pullRequestCommentUrl, htmlUrl);
    }
}
