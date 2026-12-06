package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSubmitReviewPayloadBuilder {

    private String body;
    private GitHubPullRequestReviewEvent event;

    private GitHubSubmitReviewPayloadBuilder() {}

    public static GitHubSubmitReviewPayloadBuilder builder() {
        return new GitHubSubmitReviewPayloadBuilder();
    }

    public static GitHubSubmitReviewPayloadBuilder builder(final GitHubSubmitReviewPayload from) {
        return new GitHubSubmitReviewPayloadBuilder()
                .body(from.body())
                .event(from.event());
    }

    public GitHubSubmitReviewPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubSubmitReviewPayloadBuilder event(final GitHubPullRequestReviewEvent event) {
        this.event = event;
        return this;
    }

    public GitHubSubmitReviewPayload build() {
        return new GitHubSubmitReviewPayload(body, event);
    }
}
