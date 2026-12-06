package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredStatusChecksParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredStatusChecksType;

@Generated
public final class GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder {

    private GitHubRepositoryRuleRequiredStatusChecksType type;
    private GitHubRepositoryRuleRequiredStatusChecksParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder() {}

    public static GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder builder() {
        return new GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder();
    }

    public static GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder builder(final GitHubRepositoryRuleRequiredStatusChecksDetailed from) {
        return new GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder type(final GitHubRepositoryRuleRequiredStatusChecksType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder parameters(final GitHubRepositoryRuleRequiredStatusChecksParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleRequiredStatusChecksDetailed build() {
        return new GitHubRepositoryRuleRequiredStatusChecksDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
