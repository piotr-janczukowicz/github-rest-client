package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleUpdateBuilder {

    private GitHubRepositoryRuleUpdateType type;
    private GitHubRepositoryRuleUpdateParameters parameters;

    private GitHubRepositoryRuleUpdateBuilder() {}

    public static GitHubRepositoryRuleUpdateBuilder builder() {
        return new GitHubRepositoryRuleUpdateBuilder();
    }

    public static GitHubRepositoryRuleUpdateBuilder builder(final GitHubRepositoryRuleUpdate from) {
        return new GitHubRepositoryRuleUpdateBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleUpdateBuilder type(final GitHubRepositoryRuleUpdateType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleUpdateBuilder parameters(final GitHubRepositoryRuleUpdateParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleUpdate build() {
        return new GitHubRepositoryRuleUpdate(type, parameters);
    }
}
