package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationCommitBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;
    private String blobSha;
    private String blobUrl;
    private String commitSha;
    private String commitUrl;
    private String htmlUrl;

    private GitHubSecretScanningLocationCommitBuilder() {}

    public static GitHubSecretScanningLocationCommitBuilder builder() {
        return new GitHubSecretScanningLocationCommitBuilder();
    }

    public static GitHubSecretScanningLocationCommitBuilder builder(final GitHubSecretScanningLocationCommit from) {
        return new GitHubSecretScanningLocationCommitBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .blobUrl(from.blobUrl())
                .commitSha(from.commitSha())
                .commitUrl(from.commitUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationCommitBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder startColumn(final int startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder endColumn(final int endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder blobUrl(final String blobUrl) {
        this.blobUrl = blobUrl;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubSecretScanningLocationCommitBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationCommit build() {
        return new GitHubSecretScanningLocationCommit(path, startLine, endLine, startColumn, endColumn, blobSha, blobUrl, commitSha, commitUrl, htmlUrl);
    }
}
