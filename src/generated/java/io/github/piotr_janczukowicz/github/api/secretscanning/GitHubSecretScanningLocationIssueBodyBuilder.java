package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationIssueBodyBuilder {

    private String issueBodyUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationIssueBodyBuilder() {}

    public static GitHubSecretScanningLocationIssueBodyBuilder builder() {
        return new GitHubSecretScanningLocationIssueBodyBuilder();
    }

    public static GitHubSecretScanningLocationIssueBodyBuilder builder(final GitHubSecretScanningLocationIssueBody from) {
        return new GitHubSecretScanningLocationIssueBodyBuilder()
                .issueBodyUrl(from.issueBodyUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationIssueBodyBuilder issueBodyUrl(final String issueBodyUrl) {
        this.issueBodyUrl = issueBodyUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueBodyBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueBody build() {
        return new GitHubSecretScanningLocationIssueBody(issueBodyUrl, htmlUrl);
    }
}
