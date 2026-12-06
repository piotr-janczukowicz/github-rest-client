package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFilePathRestrictionParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFilePathRestrictionType;

@Generated
public final class GitHubRepositoryRuleFilePathRestrictionDetailedBuilder {

    private GitHubRepositoryRuleFilePathRestrictionType type;
    private GitHubRepositoryRuleFilePathRestrictionParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleFilePathRestrictionDetailedBuilder() {}

    public static GitHubRepositoryRuleFilePathRestrictionDetailedBuilder builder() {
        return new GitHubRepositoryRuleFilePathRestrictionDetailedBuilder();
    }

    public static GitHubRepositoryRuleFilePathRestrictionDetailedBuilder builder(final GitHubRepositoryRuleFilePathRestrictionDetailed from) {
        return new GitHubRepositoryRuleFilePathRestrictionDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailedBuilder type(final GitHubRepositoryRuleFilePathRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailedBuilder parameters(final GitHubRepositoryRuleFilePathRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionDetailed build() {
        return new GitHubRepositoryRuleFilePathRestrictionDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
