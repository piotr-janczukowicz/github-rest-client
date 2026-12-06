package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteReviewBuilder {

    private Long id;
    private GitHubRuleSuiteReviewUser user;
    private String state;

    private GitHubRuleSuiteReviewBuilder() {}

    public static GitHubRuleSuiteReviewBuilder builder() {
        return new GitHubRuleSuiteReviewBuilder();
    }

    public static GitHubRuleSuiteReviewBuilder builder(final GitHubRuleSuiteReview from) {
        return new GitHubRuleSuiteReviewBuilder()
                .id(from.id())
                .user(from.user())
                .state(from.state());
    }

    public GitHubRuleSuiteReviewBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteReviewBuilder user(final GitHubRuleSuiteReviewUser user) {
        this.user = user;
        return this;
    }

    public GitHubRuleSuiteReviewBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubRuleSuiteReview build() {
        return new GitHubRuleSuiteReview(id, user, state);
    }
}
