package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder {

    private List<Long> repositoryIds;

    private GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId from) {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder()
                .repositoryIds(from.repositoryIds());
    }

    public GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryIdBuilder repositoryIds(final List<Long> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId build() {
        return new GitHubRepositoryRulesetConditionsRepositoryIdTargetRepositoryId(repositoryIds);
    }
}
