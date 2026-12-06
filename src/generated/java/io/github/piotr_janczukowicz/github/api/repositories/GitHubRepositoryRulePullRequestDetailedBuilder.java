package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulePullRequestParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRulePullRequestType;

@Generated
public final class GitHubRepositoryRulePullRequestDetailedBuilder {

    private GitHubRepositoryRulePullRequestType type;
    private GitHubRepositoryRulePullRequestParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRulePullRequestDetailedBuilder() {}

    public static GitHubRepositoryRulePullRequestDetailedBuilder builder() {
        return new GitHubRepositoryRulePullRequestDetailedBuilder();
    }

    public static GitHubRepositoryRulePullRequestDetailedBuilder builder(final GitHubRepositoryRulePullRequestDetailed from) {
        return new GitHubRepositoryRulePullRequestDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRulePullRequestDetailedBuilder type(final GitHubRepositoryRulePullRequestType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRulePullRequestDetailedBuilder parameters(final GitHubRepositoryRulePullRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRulePullRequestDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRulePullRequestDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRulePullRequestDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRulePullRequestDetailed build() {
        return new GitHubRepositoryRulePullRequestDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
