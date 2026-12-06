package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateReviewPayloadBuilder {

    private String body;

    private GitHubUpdateReviewPayloadBuilder() {}

    public static GitHubUpdateReviewPayloadBuilder builder() {
        return new GitHubUpdateReviewPayloadBuilder();
    }

    public static GitHubUpdateReviewPayloadBuilder builder(final GitHubUpdateReviewPayload from) {
        return new GitHubUpdateReviewPayloadBuilder()
                .body(from.body());
    }

    public GitHubUpdateReviewPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateReviewPayload build() {
        return new GitHubUpdateReviewPayload(body);
    }
}
