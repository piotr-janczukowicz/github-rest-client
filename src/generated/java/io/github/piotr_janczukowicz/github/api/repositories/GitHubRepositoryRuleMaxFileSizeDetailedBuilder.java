package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFileSizeParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleMaxFileSizeType;

@Generated
public final class GitHubRepositoryRuleMaxFileSizeDetailedBuilder {

    private GitHubRepositoryRuleMaxFileSizeType type;
    private GitHubRepositoryRuleMaxFileSizeParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleMaxFileSizeDetailedBuilder() {}

    public static GitHubRepositoryRuleMaxFileSizeDetailedBuilder builder() {
        return new GitHubRepositoryRuleMaxFileSizeDetailedBuilder();
    }

    public static GitHubRepositoryRuleMaxFileSizeDetailedBuilder builder(final GitHubRepositoryRuleMaxFileSizeDetailed from) {
        return new GitHubRepositoryRuleMaxFileSizeDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleMaxFileSizeDetailedBuilder type(final GitHubRepositoryRuleMaxFileSizeType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeDetailedBuilder parameters(final GitHubRepositoryRuleMaxFileSizeParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeDetailed build() {
        return new GitHubRepositoryRuleMaxFileSizeDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
