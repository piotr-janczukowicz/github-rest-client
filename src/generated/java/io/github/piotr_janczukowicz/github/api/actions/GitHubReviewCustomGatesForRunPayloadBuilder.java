package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewCustomGatesForRunPayloadBuilder {

    private String environmentName;
    private String comment;
    private GitHubReviewCustomGatesState state;

    private GitHubReviewCustomGatesForRunPayloadBuilder() {}

    public static GitHubReviewCustomGatesForRunPayloadBuilder builder() {
        return new GitHubReviewCustomGatesForRunPayloadBuilder();
    }

    public static GitHubReviewCustomGatesForRunPayloadBuilder builder(final GitHubReviewCustomGatesForRunPayload from) {
        return new GitHubReviewCustomGatesForRunPayloadBuilder()
                .environmentName(from.environmentName())
                .comment(from.comment())
                .state(from.state());
    }

    public GitHubReviewCustomGatesForRunPayloadBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitHubReviewCustomGatesForRunPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubReviewCustomGatesForRunPayloadBuilder state(final GitHubReviewCustomGatesState state) {
        this.state = state;
        return this;
    }

    public GitHubReviewCustomGatesForRunPayload build() {
        return new GitHubReviewCustomGatesForRunPayload(environmentName, comment, state);
    }
}
