package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCreationBuilder {

    private GitHubRepositoryRuleCreationType type;

    private GitHubRepositoryRuleCreationBuilder() {}

    public static GitHubRepositoryRuleCreationBuilder builder() {
        return new GitHubRepositoryRuleCreationBuilder();
    }

    public static GitHubRepositoryRuleCreationBuilder builder(final GitHubRepositoryRuleCreation from) {
        return new GitHubRepositoryRuleCreationBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleCreationBuilder type(final GitHubRepositoryRuleCreationType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCreation build() {
        return new GitHubRepositoryRuleCreation(type);
    }
}
