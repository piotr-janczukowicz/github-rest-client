package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleRequiredStatusChecksBuilder {

    private GitHubRepositoryRuleRequiredStatusChecksType type;
    private GitHubRepositoryRuleRequiredStatusChecksParameters parameters;

    private GitHubRepositoryRuleRequiredStatusChecksBuilder() {}

    public static GitHubRepositoryRuleRequiredStatusChecksBuilder builder() {
        return new GitHubRepositoryRuleRequiredStatusChecksBuilder();
    }

    public static GitHubRepositoryRuleRequiredStatusChecksBuilder builder(final GitHubRepositoryRuleRequiredStatusChecks from) {
        return new GitHubRepositoryRuleRequiredStatusChecksBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleRequiredStatusChecksBuilder type(final GitHubRepositoryRuleRequiredStatusChecksType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksBuilder parameters(final GitHubRepositoryRuleRequiredStatusChecksParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecks build() {
        return new GitHubRepositoryRuleRequiredStatusChecks(type, parameters);
    }
}
