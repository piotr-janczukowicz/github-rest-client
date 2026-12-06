package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredLinearHistoryType;

@Generated
public final class GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder {

    private GitHubRepositoryRuleRequiredLinearHistoryType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder() {}

    public static GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder builder() {
        return new GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder();
    }

    public static GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder builder(final GitHubRepositoryRuleRequiredLinearHistoryDetailed from) {
        return new GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder type(final GitHubRepositoryRuleRequiredLinearHistoryType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleRequiredLinearHistoryDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleRequiredLinearHistoryDetailed build() {
        return new GitHubRepositoryRuleRequiredLinearHistoryDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
