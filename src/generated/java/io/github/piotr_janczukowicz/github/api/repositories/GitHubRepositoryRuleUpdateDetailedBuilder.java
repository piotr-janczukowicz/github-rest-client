package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleUpdateParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleUpdateType;

@Generated
public final class GitHubRepositoryRuleUpdateDetailedBuilder {

    private GitHubRepositoryRuleUpdateType type;
    private GitHubRepositoryRuleUpdateParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleUpdateDetailedBuilder() {}

    public static GitHubRepositoryRuleUpdateDetailedBuilder builder() {
        return new GitHubRepositoryRuleUpdateDetailedBuilder();
    }

    public static GitHubRepositoryRuleUpdateDetailedBuilder builder(final GitHubRepositoryRuleUpdateDetailed from) {
        return new GitHubRepositoryRuleUpdateDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleUpdateDetailedBuilder type(final GitHubRepositoryRuleUpdateType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleUpdateDetailedBuilder parameters(final GitHubRepositoryRuleUpdateParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleUpdateDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleUpdateDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleUpdateDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleUpdateDetailed build() {
        return new GitHubRepositoryRuleUpdateDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
