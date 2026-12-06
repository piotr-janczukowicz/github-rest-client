package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder {

    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId;

    private GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryIdTarget from) {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder()
                .repositoryId(from.repositoryId());
    }

    public GitHubRepositoryRulesetConditionsRepositoryIdTargetBuilder repositoryId(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryIdTarget build() {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTarget(repositoryId);
    }
}
