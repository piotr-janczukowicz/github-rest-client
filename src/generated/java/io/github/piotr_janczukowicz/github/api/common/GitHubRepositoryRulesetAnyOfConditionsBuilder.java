package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetAnyOfConditionsBuilder {

    private GitHubRepositoryRulesetConditionsRefName refName;
    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;

    private GitHubRepositoryRulesetAnyOfConditionsBuilder() {}

    public static GitHubRepositoryRulesetAnyOfConditionsBuilder builder() {
        return new GitHubRepositoryRulesetAnyOfConditionsBuilder();
    }

    public static GitHubRepositoryRulesetAnyOfConditionsBuilder builder(final GitHubRepositoryRulesetAnyOfConditions from) {
        return new GitHubRepositoryRulesetAnyOfConditionsBuilder()
                .refName(from.refName())
                .repositoryName(from.repositoryName())
                .repositoryId(from.repositoryId())
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubRepositoryRulesetAnyOfConditionsBuilder refName(final GitHubRepositoryRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubRepositoryRulesetAnyOfConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRepositoryRulesetAnyOfConditionsBuilder repositoryId(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRepositoryRulesetAnyOfConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubRepositoryRulesetAnyOfConditions build() {
        return new GitHubRepositoryRulesetAnyOfConditions(refName, repositoryName, repositoryId, repositoryProperty);
    }
}
