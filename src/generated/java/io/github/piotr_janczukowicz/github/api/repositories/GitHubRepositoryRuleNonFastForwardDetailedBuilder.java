package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleNonFastForwardType;

@Generated
public final class GitHubRepositoryRuleNonFastForwardDetailedBuilder {

    private GitHubRepositoryRuleNonFastForwardType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleNonFastForwardDetailedBuilder() {}

    public static GitHubRepositoryRuleNonFastForwardDetailedBuilder builder() {
        return new GitHubRepositoryRuleNonFastForwardDetailedBuilder();
    }

    public static GitHubRepositoryRuleNonFastForwardDetailedBuilder builder(final GitHubRepositoryRuleNonFastForwardDetailed from) {
        return new GitHubRepositoryRuleNonFastForwardDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleNonFastForwardDetailedBuilder type(final GitHubRepositoryRuleNonFastForwardType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleNonFastForwardDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleNonFastForwardDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleNonFastForwardDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleNonFastForwardDetailed build() {
        return new GitHubRepositoryRuleNonFastForwardDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
