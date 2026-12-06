package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAlertLocationBuilder {

    private String path;
    private Integer startLine;
    private Integer endLine;
    private Integer startColumn;
    private Integer endColumn;

    private GitHubCodeScanningAlertLocationBuilder() {}

    public static GitHubCodeScanningAlertLocationBuilder builder() {
        return new GitHubCodeScanningAlertLocationBuilder();
    }

    public static GitHubCodeScanningAlertLocationBuilder builder(final GitHubCodeScanningAlertLocation from) {
        return new GitHubCodeScanningAlertLocationBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn());
    }

    public GitHubCodeScanningAlertLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCodeScanningAlertLocationBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCodeScanningAlertLocationBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubCodeScanningAlertLocationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubCodeScanningAlertLocationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubCodeScanningAlertLocation build() {
        return new GitHubCodeScanningAlertLocation(path, startLine, endLine, startColumn, endColumn);
    }
}
