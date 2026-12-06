package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleDeletionType;

@Generated
public final class GitHubRepositoryRuleDeletionDetailedBuilder {

    private GitHubRepositoryRuleDeletionType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleDeletionDetailedBuilder() {}

    public static GitHubRepositoryRuleDeletionDetailedBuilder builder() {
        return new GitHubRepositoryRuleDeletionDetailedBuilder();
    }

    public static GitHubRepositoryRuleDeletionDetailedBuilder builder(final GitHubRepositoryRuleDeletionDetailed from) {
        return new GitHubRepositoryRuleDeletionDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleDeletionDetailedBuilder type(final GitHubRepositoryRuleDeletionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleDeletionDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleDeletionDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleDeletionDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleDeletionDetailed build() {
        return new GitHubRepositoryRuleDeletionDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
