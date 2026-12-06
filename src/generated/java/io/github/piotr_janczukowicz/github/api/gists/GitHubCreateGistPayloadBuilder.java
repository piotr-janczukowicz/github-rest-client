package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateGistPayloadBuilder {

    private String description;
    private Map<String, GitHubCreateGistFile> files;
    private GitHubCreateGistPublic isPublic;

    private GitHubCreateGistPayloadBuilder() {}

    public static GitHubCreateGistPayloadBuilder builder() {
        return new GitHubCreateGistPayloadBuilder();
    }

    public static GitHubCreateGistPayloadBuilder builder(final GitHubCreateGistPayload from) {
        return new GitHubCreateGistPayloadBuilder()
                .description(from.description())
                .files(from.files())
                .isPublic(from.isPublic());
    }

    public GitHubCreateGistPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateGistPayloadBuilder files(final Map<String, GitHubCreateGistFile> files) {
        this.files = files;
        return this;
    }

    public GitHubCreateGistPayloadBuilder isPublic(final GitHubCreateGistPublic isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubCreateGistPayload build() {
        return new GitHubCreateGistPayload(description, files, isPublic);
    }
}
