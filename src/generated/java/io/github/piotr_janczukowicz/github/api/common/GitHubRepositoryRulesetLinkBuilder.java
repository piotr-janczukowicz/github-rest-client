package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetLinkBuilder {

    private String href;

    private GitHubRepositoryRulesetLinkBuilder() {}

    public static GitHubRepositoryRulesetLinkBuilder builder() {
        return new GitHubRepositoryRulesetLinkBuilder();
    }

    public static GitHubRepositoryRulesetLinkBuilder builder(final GitHubRepositoryRulesetLink from) {
        return new GitHubRepositoryRulesetLinkBuilder()
                .href(from.href());
    }

    public GitHubRepositoryRulesetLinkBuilder href(final String href) {
        this.href = href;
        return this;
    }

    public GitHubRepositoryRulesetLink build() {
        return new GitHubRepositoryRulesetLink(href);
    }
}
