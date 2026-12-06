package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateReviewCommentReplyPayloadBuilder {

    private String body;

    private GitHubCreateReviewCommentReplyPayloadBuilder() {}

    public static GitHubCreateReviewCommentReplyPayloadBuilder builder() {
        return new GitHubCreateReviewCommentReplyPayloadBuilder();
    }

    public static GitHubCreateReviewCommentReplyPayloadBuilder builder(final GitHubCreateReviewCommentReplyPayload from) {
        return new GitHubCreateReviewCommentReplyPayloadBuilder()
                .body(from.body());
    }

    public GitHubCreateReviewCommentReplyPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateReviewCommentReplyPayload build() {
        return new GitHubCreateReviewCommentReplyPayload(body);
    }
}
