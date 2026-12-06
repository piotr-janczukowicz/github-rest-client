package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewCustomGatesStateRequiredBuilder {

    private String environmentName;
    private GitHubReviewCustomGatesState state;
    private String comment;

    private GitHubReviewCustomGatesStateRequiredBuilder() {}

    public static GitHubReviewCustomGatesStateRequiredBuilder builder() {
        return new GitHubReviewCustomGatesStateRequiredBuilder();
    }

    public static GitHubReviewCustomGatesStateRequiredBuilder builder(final GitHubReviewCustomGatesStateRequired from) {
        return new GitHubReviewCustomGatesStateRequiredBuilder()
                .environmentName(from.environmentName())
                .state(from.state())
                .comment(from.comment());
    }

    public GitHubReviewCustomGatesStateRequiredBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitHubReviewCustomGatesStateRequiredBuilder state(final GitHubReviewCustomGatesState state) {
        this.state = state;
        return this;
    }

    public GitHubReviewCustomGatesStateRequiredBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubReviewCustomGatesStateRequired build() {
        return new GitHubReviewCustomGatesStateRequired(environmentName, state, comment);
    }
}
