package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckAnnotationBuilder {

    private String path;
    private int startLine;
    private int endLine;
    private Integer startColumn;
    private Integer endColumn;
    private String annotationLevel;
    private String title;
    private String message;
    private String rawDetails;
    private String blobHref;

    private GitHubCheckAnnotationBuilder() {}

    public static GitHubCheckAnnotationBuilder builder() {
        return new GitHubCheckAnnotationBuilder();
    }

    public static GitHubCheckAnnotationBuilder builder(final GitHubCheckAnnotation from) {
        return new GitHubCheckAnnotationBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .annotationLevel(from.annotationLevel())
                .title(from.title())
                .message(from.message())
                .rawDetails(from.rawDetails())
                .blobHref(from.blobHref());
    }

    public GitHubCheckAnnotationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCheckAnnotationBuilder startLine(final int startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCheckAnnotationBuilder endLine(final int endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubCheckAnnotationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubCheckAnnotationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubCheckAnnotationBuilder annotationLevel(final String annotationLevel) {
        this.annotationLevel = annotationLevel;
        return this;
    }

    public GitHubCheckAnnotationBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCheckAnnotationBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCheckAnnotationBuilder rawDetails(final String rawDetails) {
        this.rawDetails = rawDetails;
        return this;
    }

    public GitHubCheckAnnotationBuilder blobHref(final String blobHref) {
        this.blobHref = blobHref;
        return this;
    }

    public GitHubCheckAnnotation build() {
        return new GitHubCheckAnnotation(path, startLine, endLine, startColumn, endColumn, annotationLevel, title, message, rawDetails, blobHref);
    }
}
