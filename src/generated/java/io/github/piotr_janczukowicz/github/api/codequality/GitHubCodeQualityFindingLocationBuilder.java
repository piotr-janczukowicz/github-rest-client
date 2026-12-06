package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeQualityFindingLocationBuilder {

    private String path;
    private Integer startLine;
    private Integer startColumn;
    private Integer endLine;
    private Integer endColumn;

    private GitHubCodeQualityFindingLocationBuilder() {}

    public static GitHubCodeQualityFindingLocationBuilder builder() {
        return new GitHubCodeQualityFindingLocationBuilder();
    }

    public static GitHubCodeQualityFindingLocationBuilder builder(final GitHubCodeQualityFindingLocation from) {
        return new GitHubCodeQualityFindingLocationBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .startColumn(from.startColumn())
                .endLine(from.endLine())
                .endColumn(from.endColumn());
    }

    public GitHubCodeQualityFindingLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCodeQualityFindingLocationBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCodeQualityFindingLocationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubCodeQualityFindingLocationBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubCodeQualityFindingLocationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubCodeQualityFindingLocation build() {
        return new GitHubCodeQualityFindingLocation(path, startLine, startColumn, endLine, endColumn);
    }
}
