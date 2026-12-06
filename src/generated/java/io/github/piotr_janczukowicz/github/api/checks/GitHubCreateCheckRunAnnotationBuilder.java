package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCheckRunAnnotationBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private Integer startColumn;
    private Integer endColumn;
    private GitHubCreateCheckRunAnnotationLevel annotationLevel;
    private String message;
    private String title;
    private String rawDetails;

    private GitHubCreateCheckRunAnnotationBuilder() {}

    public static GitHubCreateCheckRunAnnotationBuilder builder() {
        return new GitHubCreateCheckRunAnnotationBuilder();
    }

    public static GitHubCreateCheckRunAnnotationBuilder builder(final GitHubCreateCheckRunAnnotation from) {
        return new GitHubCreateCheckRunAnnotationBuilder()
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

    public GitHubCreateCheckRunAnnotationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder annotationLevel(final GitHubCreateCheckRunAnnotationLevel annotationLevel) {
        this.annotationLevel = annotationLevel;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateCheckRunAnnotationBuilder rawDetails(final String rawDetails) {
        this.rawDetails = rawDetails;
        return this;
    }

    public GitHubCreateCheckRunAnnotation build() {
        return new GitHubCreateCheckRunAnnotation(path, startLine, endLine, startColumn, endColumn, annotationLevel, message, title, rawDetails);
    }
}
