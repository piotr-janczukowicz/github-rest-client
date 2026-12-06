package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrgRulesetConditionsBuilder {

    private GitHubRepositoryRulesetConditionsRefName refName;
    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;
    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId;
    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;

    private GitHubOrgRulesetConditionsBuilder() {}

    public static GitHubOrgRulesetConditionsBuilder builder() {
        return new GitHubOrgRulesetConditionsBuilder();
    }

    public static GitHubOrgRulesetConditionsBuilder builder(final GitHubOrgRulesetConditions from) {
        return new GitHubOrgRulesetConditionsBuilder()
                .refName(from.refName())
                .repositoryName(from.repositoryName())
                .repositoryId(from.repositoryId())
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubOrgRulesetConditionsBuilder refName(final GitHubRepositoryRulesetConditionsRefName refName) {
        this.refName = refName;
        return this;
    }

    public GitHubOrgRulesetConditionsBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubOrgRulesetConditionsBuilder repositoryId(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubOrgRulesetConditionsBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubOrgRulesetConditions build() {
        return new GitHubOrgRulesetConditions(refName, repositoryName, repositoryId, repositoryProperty);
    }
}
