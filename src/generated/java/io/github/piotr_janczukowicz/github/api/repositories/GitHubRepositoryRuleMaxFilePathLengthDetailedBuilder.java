package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFilePathLengthParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFilePathLengthType;

@Generated
public final class GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder {

    private GitHubRepositoryRuleMaxFilePathLengthType type;
    private GitHubRepositoryRuleMaxFilePathLengthParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder() {}

    public static GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder builder() {
        return new GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder();
    }

    public static GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder builder(final GitHubRepositoryRuleMaxFilePathLengthDetailed from) {
        return new GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder type(final GitHubRepositoryRuleMaxFilePathLengthType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder parameters(final GitHubRepositoryRuleMaxFilePathLengthParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleMaxFilePathLengthDetailed build() {
        return new GitHubRepositoryRuleMaxFilePathLengthDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
