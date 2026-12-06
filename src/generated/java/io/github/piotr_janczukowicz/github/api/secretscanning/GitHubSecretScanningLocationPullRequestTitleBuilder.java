package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationPullRequestTitleBuilder {

    private String pullRequestTitleUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationPullRequestTitleBuilder() {}

    public static GitHubSecretScanningLocationPullRequestTitleBuilder builder() {
        return new GitHubSecretScanningLocationPullRequestTitleBuilder();
    }

    public static GitHubSecretScanningLocationPullRequestTitleBuilder builder(final GitHubSecretScanningLocationPullRequestTitle from) {
        return new GitHubSecretScanningLocationPullRequestTitleBuilder()
                .pullRequestTitleUrl(from.pullRequestTitleUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationPullRequestTitleBuilder pullRequestTitleUrl(final String pullRequestTitleUrl) {
        this.pullRequestTitleUrl = pullRequestTitleUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestTitleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationPullRequestTitle build() {
        return new GitHubSecretScanningLocationPullRequestTitle(pullRequestTitleUrl, htmlUrl);
    }
}
