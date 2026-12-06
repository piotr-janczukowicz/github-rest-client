package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleRulesetInfoBuilder {

    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleRulesetInfoBuilder() {}

    public static GitHubRepositoryRuleRulesetInfoBuilder builder() {
        return new GitHubRepositoryRuleRulesetInfoBuilder();
    }

    public static GitHubRepositoryRuleRulesetInfoBuilder builder(final GitHubRepositoryRuleRulesetInfo from) {
        return new GitHubRepositoryRuleRulesetInfoBuilder()
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleRulesetInfoBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleRulesetInfoBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleRulesetInfoBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleRulesetInfo build() {
        return new GitHubRepositoryRuleRulesetInfo(rulesetSourceType, rulesetSource, rulesetId);
    }
}
