package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistSimpleForkOfFileBuilder {

    private String filename;
    private String type;
    private String language;
    private String rawUrl;
    private Long size;

    private GitHubGistSimpleForkOfFileBuilder() {}

    public static GitHubGistSimpleForkOfFileBuilder builder() {
        return new GitHubGistSimpleForkOfFileBuilder();
    }

    public static GitHubGistSimpleForkOfFileBuilder builder(final GitHubGistSimpleForkOfFile from) {
        return new GitHubGistSimpleForkOfFileBuilder()
                .filename(from.filename())
                .type(from.type())
                .language(from.language())
                .rawUrl(from.rawUrl())
                .size(from.size());
    }

    public GitHubGistSimpleForkOfFileBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubGistSimpleForkOfFileBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGistSimpleForkOfFileBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubGistSimpleForkOfFileBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitHubGistSimpleForkOfFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubGistSimpleForkOfFile build() {
        return new GitHubGistSimpleForkOfFile(filename, type, language, rawUrl, size);
    }
}
