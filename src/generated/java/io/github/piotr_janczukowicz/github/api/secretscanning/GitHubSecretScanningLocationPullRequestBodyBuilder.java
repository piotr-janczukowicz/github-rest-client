package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationPullRequestBodyBuilder {

    private String pullRequestBodyUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationPullRequestBodyBuilder() {}

    public static GitHubSecretScanningLocationPullRequestBodyBuilder builder() {
        return new GitHubSecretScanningLocationPullRequestBodyBuilder();
    }

    public static GitHubSecretScanningLocationPullRequestBodyBuilder builder(final GitHubSecretScanningLocationPullRequestBody from) {
        return new GitHubSecretScanningLocationPullRequestBodyBuilder()
                .pullRequestBodyUrl(from.pullRequestBodyUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationPullRequestBodyBuilder pullRequestBodyUrl(final String pullRequestBodyUrl) {
        this.pullRequestBodyUrl = pullRequestBodyUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestBodyBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestBody build() {
        return new GitHubSecretScanningLocationPullRequestBody(pullRequestBodyUrl, htmlUrl);
    }
}
