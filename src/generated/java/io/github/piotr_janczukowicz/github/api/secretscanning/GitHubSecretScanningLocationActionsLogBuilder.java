package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningLocationActionsLogBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private int startColumn;
    private int endColumn;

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
                .endColumn(from.endColumn());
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

    public GitHubSecretScanningLocationActionsLog build() {
        return new GitHubSecretScanningLocationActionsLog(path, startLine, endLine, startColumn, endColumn);
    }
}
