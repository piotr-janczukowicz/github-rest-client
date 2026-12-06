package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleWorkflowsParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleWorkflowsType;

@Generated
public final class GitHubRepositoryRuleWorkflowsDetailedBuilder {

    private GitHubRepositoryRuleWorkflowsType type;
    private GitHubRepositoryRuleWorkflowsParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleWorkflowsDetailedBuilder() {}

    public static GitHubRepositoryRuleWorkflowsDetailedBuilder builder() {
        return new GitHubRepositoryRuleWorkflowsDetailedBuilder();
    }

    public static GitHubRepositoryRuleWorkflowsDetailedBuilder builder(final GitHubRepositoryRuleWorkflowsDetailed from) {
        return new GitHubRepositoryRuleWorkflowsDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleWorkflowsDetailedBuilder type(final GitHubRepositoryRuleWorkflowsType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsDetailedBuilder parameters(final GitHubRepositoryRuleWorkflowsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsDetailed build() {
        return new GitHubRepositoryRuleWorkflowsDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
