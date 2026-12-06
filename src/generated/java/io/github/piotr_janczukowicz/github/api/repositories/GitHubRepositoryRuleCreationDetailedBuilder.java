package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCreationType;

@Generated
public final class GitHubRepositoryRuleCreationDetailedBuilder {

    private GitHubRepositoryRuleCreationType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCreationDetailedBuilder() {}

    public static GitHubRepositoryRuleCreationDetailedBuilder builder() {
        return new GitHubRepositoryRuleCreationDetailedBuilder();
    }

    public static GitHubRepositoryRuleCreationDetailedBuilder builder(final GitHubRepositoryRuleCreationDetailed from) {
        return new GitHubRepositoryRuleCreationDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCreationDetailedBuilder type(final GitHubRepositoryRuleCreationType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCreationDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCreationDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCreationDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCreationDetailed build() {
        return new GitHubRepositoryRuleCreationDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
