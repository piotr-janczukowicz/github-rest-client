package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationIssueTitleBuilder {

    private String issueTitleUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationIssueTitleBuilder() {}

    public static GitHubSecretScanningLocationIssueTitleBuilder builder() {
        return new GitHubSecretScanningLocationIssueTitleBuilder();
    }

    public static GitHubSecretScanningLocationIssueTitleBuilder builder(final GitHubSecretScanningLocationIssueTitle from) {
        return new GitHubSecretScanningLocationIssueTitleBuilder()
                .issueTitleUrl(from.issueTitleUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationIssueTitleBuilder issueTitleUrl(final String issueTitleUrl) {
        this.issueTitleUrl = issueTitleUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueTitleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueTitle build() {
        return new GitHubSecretScanningLocationIssueTitle(issueTitleUrl, htmlUrl);
    }
}
