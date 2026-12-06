package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitterEmailPatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitterEmailPatternType;

@Generated
public final class GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder {

    private GitHubRepositoryRuleCommitterEmailPatternType type;
    private GitHubRepositoryRuleCommitterEmailPatternParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder() {}

    public static GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder builder() {
        return new GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder();
    }

    public static GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder builder(final GitHubRepositoryRuleCommitterEmailPatternDetailed from) {
        return new GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder type(final GitHubRepositoryRuleCommitterEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder parameters(final GitHubRepositoryRuleCommitterEmailPatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCommitterEmailPatternDetailed build() {
        return new GitHubRepositoryRuleCommitterEmailPatternDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
