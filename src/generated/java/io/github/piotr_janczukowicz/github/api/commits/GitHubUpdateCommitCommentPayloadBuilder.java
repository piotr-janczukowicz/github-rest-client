package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCommitCommentPayloadBuilder {

    private String body;

    private GitHubUpdateCommitCommentPayloadBuilder() {}

    public static GitHubUpdateCommitCommentPayloadBuilder builder() {
        return new GitHubUpdateCommitCommentPayloadBuilder();
    }

    public static GitHubUpdateCommitCommentPayloadBuilder builder(final GitHubUpdateCommitCommentPayload from) {
        return new GitHubUpdateCommitCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubUpdateCommitCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateCommitCommentPayload build() {
        return new GitHubUpdateCommitCommentPayload(body);
    }
}
