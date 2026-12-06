package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateReviewCommentPayloadBuilder {

    private String body;

    private GitHubUpdateReviewCommentPayloadBuilder() {}

    public static GitHubUpdateReviewCommentPayloadBuilder builder() {
        return new GitHubUpdateReviewCommentPayloadBuilder();
    }

    public static GitHubUpdateReviewCommentPayloadBuilder builder(final GitHubUpdateReviewCommentPayload from) {
        return new GitHubUpdateReviewCommentPayloadBuilder()
                .body(from.body());
    }

    public GitHubUpdateReviewCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateReviewCommentPayload build() {
        return new GitHubUpdateReviewCommentPayload(body);
    }
}
