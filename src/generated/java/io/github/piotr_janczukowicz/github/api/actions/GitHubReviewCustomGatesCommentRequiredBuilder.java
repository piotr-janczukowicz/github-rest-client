package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewCustomGatesCommentRequiredBuilder {

    private String environmentName;
    private String comment;

    private GitHubReviewCustomGatesCommentRequiredBuilder() {}

    public static GitHubReviewCustomGatesCommentRequiredBuilder builder() {
        return new GitHubReviewCustomGatesCommentRequiredBuilder();
    }

    public static GitHubReviewCustomGatesCommentRequiredBuilder builder(final GitHubReviewCustomGatesCommentRequired from) {
        return new GitHubReviewCustomGatesCommentRequiredBuilder()
                .environmentName(from.environmentName())
                .comment(from.comment());
    }

    public GitHubReviewCustomGatesCommentRequiredBuilder environmentName(final String environmentName) {
        this.environmentName = environmentName;
        return this;
    }

    public GitHubReviewCustomGatesCommentRequiredBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubReviewCustomGatesCommentRequired build() {
        return new GitHubReviewCustomGatesCommentRequired(environmentName, comment);
    }
}
