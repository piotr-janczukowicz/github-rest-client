package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuitePullRequestUserBuilder {

    private Long id;
    private String login;
    private String type;

    private GitHubRuleSuitePullRequestUserBuilder() {}

    public static GitHubRuleSuitePullRequestUserBuilder builder() {
        return new GitHubRuleSuitePullRequestUserBuilder();
    }

    public static GitHubRuleSuitePullRequestUserBuilder builder(final GitHubRuleSuitePullRequestUser from) {
        return new GitHubRuleSuitePullRequestUserBuilder()
                .id(from.id())
                .login(from.login())
                .type(from.type());
    }

    public GitHubRuleSuitePullRequestUserBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuitePullRequestUserBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRuleSuitePullRequestUserBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRuleSuitePullRequestUser build() {
        return new GitHubRuleSuitePullRequestUser(id, login, type);
    }
}
