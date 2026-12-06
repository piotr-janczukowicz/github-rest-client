package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleTagNamePatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleTagNamePatternType;

@Generated
public final class GitHubRepositoryRuleTagNamePatternDetailedBuilder {

    private GitHubRepositoryRuleTagNamePatternType type;
    private GitHubRepositoryRuleTagNamePatternParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleTagNamePatternDetailedBuilder() {}

    public static GitHubRepositoryRuleTagNamePatternDetailedBuilder builder() {
        return new GitHubRepositoryRuleTagNamePatternDetailedBuilder();
    }

    public static GitHubRepositoryRuleTagNamePatternDetailedBuilder builder(final GitHubRepositoryRuleTagNamePatternDetailed from) {
        return new GitHubRepositoryRuleTagNamePatternDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleTagNamePatternDetailedBuilder type(final GitHubRepositoryRuleTagNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternDetailedBuilder parameters(final GitHubRepositoryRuleTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternDetailed build() {
        return new GitHubRepositoryRuleTagNamePatternDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
