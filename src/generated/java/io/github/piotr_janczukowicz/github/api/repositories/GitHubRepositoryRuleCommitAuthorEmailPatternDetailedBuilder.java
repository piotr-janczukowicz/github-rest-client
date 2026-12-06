package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitAuthorEmailPatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitAuthorEmailPatternType;

@Generated
public final class GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder {

    private GitHubRepositoryRuleCommitAuthorEmailPatternType type;
    private GitHubRepositoryRuleCommitAuthorEmailPatternParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder() {}

    public static GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder builder() {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder();
    }

    public static GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder builder(final GitHubRepositoryRuleCommitAuthorEmailPatternDetailed from) {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder type(final GitHubRepositoryRuleCommitAuthorEmailPatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder parameters(final GitHubRepositoryRuleCommitAuthorEmailPatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCommitAuthorEmailPatternDetailed build() {
        return new GitHubRepositoryRuleCommitAuthorEmailPatternDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
