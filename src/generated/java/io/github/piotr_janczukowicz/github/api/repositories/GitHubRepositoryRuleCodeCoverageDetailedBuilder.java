package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeCoverageParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeCoverageType;

@Generated
public final class GitHubRepositoryRuleCodeCoverageDetailedBuilder {

    private GitHubRepositoryRuleCodeCoverageType type;
    private GitHubRepositoryRuleCodeCoverageParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCodeCoverageDetailedBuilder() {}

    public static GitHubRepositoryRuleCodeCoverageDetailedBuilder builder() {
        return new GitHubRepositoryRuleCodeCoverageDetailedBuilder();
    }

    public static GitHubRepositoryRuleCodeCoverageDetailedBuilder builder(final GitHubRepositoryRuleCodeCoverageDetailed from) {
        return new GitHubRepositoryRuleCodeCoverageDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCodeCoverageDetailedBuilder type(final GitHubRepositoryRuleCodeCoverageType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageDetailedBuilder parameters(final GitHubRepositoryRuleCodeCoverageParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageDetailed build() {
        return new GitHubRepositoryRuleCodeCoverageDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
