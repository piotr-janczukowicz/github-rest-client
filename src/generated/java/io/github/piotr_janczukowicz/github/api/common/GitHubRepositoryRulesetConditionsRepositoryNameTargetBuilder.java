package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder {

    private GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName;

    private GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryNameTarget from) {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder()
                .repositoryName(from.repositoryName());
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder repositoryName(final GitHubRepositoryRulesetConditionsRepositoryNameTargetRepositoryName repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryNameTarget build() {
        return new GitHubRepositoryRulesetConditionsRepositoryNameTarget(repositoryName);
    }
}
