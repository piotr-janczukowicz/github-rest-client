package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteReviewUserBuilder {

    private Long id;
    private String login;
    private String type;

    private GitHubRuleSuiteReviewUserBuilder() {}

    public static GitHubRuleSuiteReviewUserBuilder builder() {
        return new GitHubRuleSuiteReviewUserBuilder();
    }

    public static GitHubRuleSuiteReviewUserBuilder builder(final GitHubRuleSuiteReviewUser from) {
        return new GitHubRuleSuiteReviewUserBuilder()
                .id(from.id())
                .login(from.login())
                .type(from.type());
    }

    public GitHubRuleSuiteReviewUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteReviewUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRuleSuiteReviewUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRuleSuiteReviewUser build() {
        return new GitHubRuleSuiteReviewUser(id, login, type);
    }
}
