package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCheckRunAnnotationBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private Integer startColumn;
    private Integer endColumn;
    private GitHubUpdateCheckRunAnnotationLevel annotationLevel;
    private String message;
    private String title;
    private String rawDetails;

    private GitHubUpdateCheckRunAnnotationBuilder() {}

    public static GitHubUpdateCheckRunAnnotationBuilder builder() {
        return new GitHubUpdateCheckRunAnnotationBuilder();
    }

    public static GitHubUpdateCheckRunAnnotationBuilder builder(final GitHubUpdateCheckRunAnnotation from) {
        return new GitHubUpdateCheckRunAnnotationBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .annotationLevel(from.annotationLevel())
                .message(from.message())
                .title(from.title())
                .rawDetails(from.rawDetails());
    }

    public GitHubUpdateCheckRunAnnotationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder annotationLevel(final GitHubUpdateCheckRunAnnotationLevel annotationLevel) {
        this.annotationLevel = annotationLevel;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateCheckRunAnnotationBuilder rawDetails(final String rawDetails) {
        this.rawDetails = rawDetails;
        return this;
    }

    public GitHubUpdateCheckRunAnnotation build() {
        return new GitHubUpdateCheckRunAnnotation(path, startLine, endLine, startColumn, endColumn, annotationLevel, message, title, rawDetails);
    }
}
