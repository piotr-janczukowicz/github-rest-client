package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCopilotCodeReviewParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCopilotCodeReviewType;

@Generated
public final class GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder {

    private GitHubRepositoryRuleCopilotCodeReviewType type;
    private GitHubRepositoryRuleCopilotCodeReviewParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder() {}

    public static GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder builder() {
        return new GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder();
    }

    public static GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder builder(final GitHubRepositoryRuleCopilotCodeReviewDetailed from) {
        return new GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder type(final GitHubRepositoryRuleCopilotCodeReviewType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder parameters(final GitHubRepositoryRuleCopilotCodeReviewParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCopilotCodeReviewDetailed build() {
        return new GitHubRepositoryRuleCopilotCodeReviewDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
