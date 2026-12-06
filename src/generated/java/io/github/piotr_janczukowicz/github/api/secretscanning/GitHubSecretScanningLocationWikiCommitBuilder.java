package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationWikiCommitBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;
    private String blobSha;
    private String pageUrl;
    private String commitSha;
    private String commitUrl;

    private GitHubSecretScanningLocationWikiCommitBuilder() {}

    public static GitHubSecretScanningLocationWikiCommitBuilder builder() {
        return new GitHubSecretScanningLocationWikiCommitBuilder();
    }

    public static GitHubSecretScanningLocationWikiCommitBuilder builder(final GitHubSecretScanningLocationWikiCommit from) {
        return new GitHubSecretScanningLocationWikiCommitBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .pageUrl(from.pageUrl())
                .commitSha(from.commitSha())
                .commitUrl(from.commitUrl());
    }

    public GitHubSecretScanningLocationWikiCommitBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder startColumn(final int startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder endColumn(final int endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder pageUrl(final String pageUrl) {
        this.pageUrl = pageUrl;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommitBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubSecretScanningLocationWikiCommit build() {
        return new GitHubSecretScanningLocationWikiCommit(path, startLine, endLine, startColumn, endColumn, blobSha, pageUrl, commitSha, commitUrl);
    }
}
