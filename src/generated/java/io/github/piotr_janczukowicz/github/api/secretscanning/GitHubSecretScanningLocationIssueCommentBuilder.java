package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationIssueCommentBuilder {

    private String issueCommentUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationIssueCommentBuilder() {}

    public static GitHubSecretScanningLocationIssueCommentBuilder builder() {
        return new GitHubSecretScanningLocationIssueCommentBuilder();
    }

    public static GitHubSecretScanningLocationIssueCommentBuilder builder(final GitHubSecretScanningLocationIssueComment from) {
        return new GitHubSecretScanningLocationIssueCommentBuilder()
                .issueCommentUrl(from.issueCommentUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationIssueCommentBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationIssueComment build() {
        return new GitHubSecretScanningLocationIssueComment(issueCommentUrl, htmlUrl);
    }
}
