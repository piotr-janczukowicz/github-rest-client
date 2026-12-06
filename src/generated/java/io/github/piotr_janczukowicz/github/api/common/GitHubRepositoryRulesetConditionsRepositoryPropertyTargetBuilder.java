package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder {

    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty;

    private GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryPropertyTarget from) {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder()
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertyTargetBuilder repositoryProperty(final GitHubRepositoryRulesetConditionsRepositoryPropertyTargetRepositoryProperty repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertyTarget build() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertyTarget(repositoryProperty);
    }
}
