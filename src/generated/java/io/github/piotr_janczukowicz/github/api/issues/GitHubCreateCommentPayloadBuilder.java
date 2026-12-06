package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCommentPayloadBuilder {

    private String body;

    private GitHubCreateCommentPayloadBuilder() {}

    public static GitHubCreateCommentPayloadBuilder builder() {
        return new GitHubCreateCommentPayloadBuilder();
    }

    public static GitHubCreateCommentPayloadBuilder builder(final GitHubCreateCommentPayload from) {
        return new GitHubCreateCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubCreateCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateCommentPayload build() {
        return new GitHubCreateCommentPayload(body);
    }
}
