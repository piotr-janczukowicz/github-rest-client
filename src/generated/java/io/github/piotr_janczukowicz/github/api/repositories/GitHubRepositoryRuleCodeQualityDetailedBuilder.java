package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeQualityParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeQualityType;

@Generated
public final class GitHubRepositoryRuleCodeQualityDetailedBuilder {

    private GitHubRepositoryRuleCodeQualityType type;
    private GitHubRepositoryRuleCodeQualityParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCodeQualityDetailedBuilder() {}

    public static GitHubRepositoryRuleCodeQualityDetailedBuilder builder() {
        return new GitHubRepositoryRuleCodeQualityDetailedBuilder();
    }

    public static GitHubRepositoryRuleCodeQualityDetailedBuilder builder(final GitHubRepositoryRuleCodeQualityDetailed from) {
        return new GitHubRepositoryRuleCodeQualityDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCodeQualityDetailedBuilder type(final GitHubRepositoryRuleCodeQualityType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityDetailedBuilder parameters(final GitHubRepositoryRuleCodeQualityParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityDetailed build() {
        return new GitHubRepositoryRuleCodeQualityDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
