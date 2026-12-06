package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleBranchNamePatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleBranchNamePatternType;

@Generated
public final class GitHubRepositoryRuleBranchNamePatternDetailedBuilder {

    private GitHubRepositoryRuleBranchNamePatternType type;
    private GitHubRepositoryRuleBranchNamePatternParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleBranchNamePatternDetailedBuilder() {}

    public static GitHubRepositoryRuleBranchNamePatternDetailedBuilder builder() {
        return new GitHubRepositoryRuleBranchNamePatternDetailedBuilder();
    }

    public static GitHubRepositoryRuleBranchNamePatternDetailedBuilder builder(final GitHubRepositoryRuleBranchNamePatternDetailed from) {
        return new GitHubRepositoryRuleBranchNamePatternDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleBranchNamePatternDetailedBuilder type(final GitHubRepositoryRuleBranchNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternDetailedBuilder parameters(final GitHubRepositoryRuleBranchNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternDetailed build() {
        return new GitHubRepositoryRuleBranchNamePatternDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
