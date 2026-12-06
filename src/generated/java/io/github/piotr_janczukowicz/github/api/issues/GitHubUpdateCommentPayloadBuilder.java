package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCommentPayloadBuilder {

    private String body;

    private GitHubUpdateCommentPayloadBuilder() {}

    public static GitHubUpdateCommentPayloadBuilder builder() {
        return new GitHubUpdateCommentPayloadBuilder();
    }

    public static GitHubUpdateCommentPayloadBuilder builder(final GitHubUpdateCommentPayload from) {
        return new GitHubUpdateCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubUpdateCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateCommentPayload build() {
        return new GitHubUpdateCommentPayload(body);
    }
}
