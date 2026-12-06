package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateGistFileBuilder {

    private String content;
    private OptionalNull<String> filename;

    private GitHubUpdateGistFileBuilder() {}

    public static GitHubUpdateGistFileBuilder builder() {
        return new GitHubUpdateGistFileBuilder();
    }

    public static GitHubUpdateGistFileBuilder builder(final GitHubUpdateGistFile from) {
        return new GitHubUpdateGistFileBuilder()
                .content(from.content())
                .filename(from.filename());
    }

    public GitHubUpdateGistFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubUpdateGistFileBuilder filename(final OptionalNull<String> filename) {
        this.filename = filename;
        return this;
    }

    public GitHubUpdateGistFile build() {
        return new GitHubUpdateGistFile(content, filename);
    }
}
