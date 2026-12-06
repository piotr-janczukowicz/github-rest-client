package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistSimpleFileBuilder {

    private String filename;
    private String type;
    private String language;
    private String rawUrl;
    private Long size;
    private Boolean truncated;
    private String content;
    private String encoding;

    private GitHubGistSimpleFileBuilder() {}

    public static GitHubGistSimpleFileBuilder builder() {
        return new GitHubGistSimpleFileBuilder();
    }

    public static GitHubGistSimpleFileBuilder builder(final GitHubGistSimpleFile from) {
        return new GitHubGistSimpleFileBuilder()
                .filename(from.filename())
                .type(from.type())
                .language(from.language())
                .rawUrl(from.rawUrl())
                .size(from.size())
                .truncated(from.truncated())
                .content(from.content())
                .encoding(from.encoding());
    }

    public GitHubGistSimpleFileBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubGistSimpleFileBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGistSimpleFileBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubGistSimpleFileBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitHubGistSimpleFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubGistSimpleFileBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubGistSimpleFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubGistSimpleFileBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubGistSimpleFile build() {
        return new GitHubGistSimpleFile(filename, type, language, rawUrl, size, truncated, content, encoding);
    }
}
