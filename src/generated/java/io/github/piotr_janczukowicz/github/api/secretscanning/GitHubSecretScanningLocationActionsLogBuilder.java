package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationActionsLogBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;
    private String commitSha;
    private Long workflowRunId;
    private Long jobId;
    private String htmlUrl;

    private GitHubSecretScanningLocationActionsLogBuilder() {}

    public static GitHubSecretScanningLocationActionsLogBuilder builder() {
        return new GitHubSecretScanningLocationActionsLogBuilder();
    }

    public static GitHubSecretScanningLocationActionsLogBuilder builder(final GitHubSecretScanningLocationActionsLog from) {
        return new GitHubSecretScanningLocationActionsLogBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .commitSha(from.commitSha())
                .workflowRunId(from.workflowRunId())
                .jobId(from.jobId())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningLocationActionsLogBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder startColumn(final int startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder endColumn(final int endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder workflowRunId(final Long workflowRunId) {
        this.workflowRunId = workflowRunId;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubSecretScanningLocationActionsLogBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningLocationActionsLog build() {
        return new GitHubSecretScanningLocationActionsLog(path, startLine, endLine, startColumn, endColumn, commitSha, workflowRunId, jobId, htmlUrl);
    }
}
