package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredSignaturesType;

@Generated
public final class GitHubRepositoryRuleRequiredSignaturesDetailedBuilder {

    private GitHubRepositoryRuleRequiredSignaturesType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleRequiredSignaturesDetailedBuilder() {}

    public static GitHubRepositoryRuleRequiredSignaturesDetailedBuilder builder() {
        return new GitHubRepositoryRuleRequiredSignaturesDetailedBuilder();
    }

    public static GitHubRepositoryRuleRequiredSignaturesDetailedBuilder builder(final GitHubRepositoryRuleRequiredSignaturesDetailed from) {
        return new GitHubRepositoryRuleRequiredSignaturesDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleRequiredSignaturesDetailedBuilder type(final GitHubRepositoryRuleRequiredSignaturesType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredSignaturesDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleRequiredSignaturesDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleRequiredSignaturesDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleRequiredSignaturesDetailed build() {
        return new GitHubRepositoryRuleRequiredSignaturesDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
