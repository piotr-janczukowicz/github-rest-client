package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetLinksBuilder {

    private GitHubRepositoryRulesetLink self;
    private GitHubRepositoryRulesetLink html;

    private GitHubRepositoryRulesetLinksBuilder() {}

    public static GitHubRepositoryRulesetLinksBuilder builder() {
        return new GitHubRepositoryRulesetLinksBuilder();
    }

    public static GitHubRepositoryRulesetLinksBuilder builder(final GitHubRepositoryRulesetLinks from) {
        return new GitHubRepositoryRulesetLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public GitHubRepositoryRulesetLinksBuilder self(final GitHubRepositoryRulesetLink self) {
        this.self = self;
        return this;
    }

    public GitHubRepositoryRulesetLinksBuilder html(final GitHubRepositoryRulesetLink html) {
        this.html = html;
        return this;
    }

    public GitHubRepositoryRulesetLinks build() {
        return new GitHubRepositoryRulesetLinks(self, html);
    }
}
