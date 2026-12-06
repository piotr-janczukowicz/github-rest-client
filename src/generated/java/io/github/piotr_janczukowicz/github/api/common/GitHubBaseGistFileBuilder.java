package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBaseGistFileBuilder {

    private String filename;
    private String type;
    private String language;
    private String rawUrl;
    private Long size;
    private String encoding;

    private GitHubBaseGistFileBuilder() {}

    public static GitHubBaseGistFileBuilder builder() {
        return new GitHubBaseGistFileBuilder();
    }

    public static GitHubBaseGistFileBuilder builder(final GitHubBaseGistFile from) {
        return new GitHubBaseGistFileBuilder()
                .filename(from.filename())
                .type(from.type())
                .language(from.language())
                .rawUrl(from.rawUrl())
                .size(from.size())
                .encoding(from.encoding());
    }

    public GitHubBaseGistFileBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubBaseGistFileBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubBaseGistFileBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubBaseGistFileBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitHubBaseGistFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubBaseGistFileBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubBaseGistFile build() {
        return new GitHubBaseGistFile(filename, type, language, rawUrl, size, encoding);
    }
}
