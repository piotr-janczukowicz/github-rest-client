package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFileExtensionRestrictionParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleFileExtensionRestrictionType;

@Generated
public final class GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder {

    private GitHubRepositoryRuleFileExtensionRestrictionType type;
    private GitHubRepositoryRuleFileExtensionRestrictionParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder() {}

    public static GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder builder() {
        return new GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder();
    }

    public static GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder builder(final GitHubRepositoryRuleFileExtensionRestrictionDetailed from) {
        return new GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder type(final GitHubRepositoryRuleFileExtensionRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder parameters(final GitHubRepositoryRuleFileExtensionRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionDetailed build() {
        return new GitHubRepositoryRuleFileExtensionRestrictionDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
