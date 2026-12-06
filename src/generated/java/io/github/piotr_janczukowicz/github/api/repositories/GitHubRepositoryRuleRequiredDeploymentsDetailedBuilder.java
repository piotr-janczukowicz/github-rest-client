package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredDeploymentsParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleRequiredDeploymentsType;

@Generated
public final class GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder {

    private GitHubRepositoryRuleRequiredDeploymentsType type;
    private GitHubRepositoryRuleRequiredDeploymentsParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder() {}

    public static GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder builder() {
        return new GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder();
    }

    public static GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder builder(final GitHubRepositoryRuleRequiredDeploymentsDetailed from) {
        return new GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder type(final GitHubRepositoryRuleRequiredDeploymentsType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder parameters(final GitHubRepositoryRuleRequiredDeploymentsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsDetailed build() {
        return new GitHubRepositoryRuleRequiredDeploymentsDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
