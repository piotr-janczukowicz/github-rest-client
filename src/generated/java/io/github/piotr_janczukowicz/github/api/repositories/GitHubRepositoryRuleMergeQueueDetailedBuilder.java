package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMergeQueueParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMergeQueueType;

@Generated
public final class GitHubRepositoryRuleMergeQueueDetailedBuilder {

    private GitHubRepositoryRuleMergeQueueType type;
    private GitHubRepositoryRuleMergeQueueParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleMergeQueueDetailedBuilder() {}

    public static GitHubRepositoryRuleMergeQueueDetailedBuilder builder() {
        return new GitHubRepositoryRuleMergeQueueDetailedBuilder();
    }

    public static GitHubRepositoryRuleMergeQueueDetailedBuilder builder(final GitHubRepositoryRuleMergeQueueDetailed from) {
        return new GitHubRepositoryRuleMergeQueueDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleMergeQueueDetailedBuilder type(final GitHubRepositoryRuleMergeQueueType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueDetailedBuilder parameters(final GitHubRepositoryRuleMergeQueueParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueDetailed build() {
        return new GitHubRepositoryRuleMergeQueueDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
