package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitMessagePatternParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCommitMessagePatternType;

@Generated
public final class GitHubRepositoryRuleCommitMessagePatternDetailedBuilder {

    private GitHubRepositoryRuleCommitMessagePatternType type;
    private GitHubRepositoryRuleCommitMessagePatternParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCommitMessagePatternDetailedBuilder() {}

    public static GitHubRepositoryRuleCommitMessagePatternDetailedBuilder builder() {
        return new GitHubRepositoryRuleCommitMessagePatternDetailedBuilder();
    }

    public static GitHubRepositoryRuleCommitMessagePatternDetailedBuilder builder(final GitHubRepositoryRuleCommitMessagePatternDetailed from) {
        return new GitHubRepositoryRuleCommitMessagePatternDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailedBuilder type(final GitHubRepositoryRuleCommitMessagePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailedBuilder parameters(final GitHubRepositoryRuleCommitMessagePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternDetailed build() {
        return new GitHubRepositoryRuleCommitMessagePatternDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
