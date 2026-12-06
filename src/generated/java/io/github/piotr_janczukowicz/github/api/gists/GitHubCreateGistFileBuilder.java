package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateGistFileBuilder {

    private String content;

    private GitHubCreateGistFileBuilder() {}

    public static GitHubCreateGistFileBuilder builder() {
        return new GitHubCreateGistFileBuilder();
    }

    public static GitHubCreateGistFileBuilder builder(final GitHubCreateGistFile from) {
        return new GitHubCreateGistFileBuilder()
                .content(from.content());
    }

    public GitHubCreateGistFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubCreateGistFile build() {
        return new GitHubCreateGistFile(content);
    }
}
