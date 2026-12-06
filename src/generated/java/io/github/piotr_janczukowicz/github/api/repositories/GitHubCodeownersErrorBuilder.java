package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeownersErrorBuilder {

    private int line;
    private int column;
    private String source;
    private String kind;
    private String suggestion;
    private String message;
    private String path;

    private GitHubCodeownersErrorBuilder() {}

    public static GitHubCodeownersErrorBuilder builder() {
        return new GitHubCodeownersErrorBuilder();
    }

    public static GitHubCodeownersErrorBuilder builder(final GitHubCodeownersError from) {
        return new GitHubCodeownersErrorBuilder()
                .line(from.line())
                .column(from.column())
                .source(from.source())
                .kind(from.kind())
                .suggestion(from.suggestion())
                .message(from.message())
                .path(from.path());
    }

    public GitHubCodeownersErrorBuilder line(final int line) {
        this.line = line;
        return this;
    }

    public GitHubCodeownersErrorBuilder column(final int column) {
        this.column = column;
        return this;
    }

    public GitHubCodeownersErrorBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubCodeownersErrorBuilder kind(final String kind) {
        this.kind = kind;
        return this;
    }

    public GitHubCodeownersErrorBuilder suggestion(final String suggestion) {
        this.suggestion = suggestion;
        return this;
    }

    public GitHubCodeownersErrorBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCodeownersErrorBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCodeownersError build() {
        return new GitHubCodeownersError(line, column, source, kind, suggestion, message, path);
    }
}
