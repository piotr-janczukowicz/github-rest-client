package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDraftItemPayloadBuilder {

    private String title;
    private String body;

    private GitHubCreateDraftItemPayloadBuilder() {}

    public static GitHubCreateDraftItemPayloadBuilder builder() {
        return new GitHubCreateDraftItemPayloadBuilder();
    }

    public static GitHubCreateDraftItemPayloadBuilder builder(final GitHubCreateDraftItemPayload from) {
        return new GitHubCreateDraftItemPayloadBuilder()
                .title(from.title())
                .body(from.body());
    }

    public GitHubCreateDraftItemPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateDraftItemPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateDraftItemPayload build() {
        return new GitHubCreateDraftItemPayload(title, body);
    }
}
