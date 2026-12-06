package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeScanningParameters;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleCodeScanningType;

@Generated
public final class GitHubRepositoryRuleCodeScanningDetailedBuilder {

    private GitHubRepositoryRuleCodeScanningType type;
    private GitHubRepositoryRuleCodeScanningParameters parameters;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleCodeScanningDetailedBuilder() {}

    public static GitHubRepositoryRuleCodeScanningDetailedBuilder builder() {
        return new GitHubRepositoryRuleCodeScanningDetailedBuilder();
    }

    public static GitHubRepositoryRuleCodeScanningDetailedBuilder builder(final GitHubRepositoryRuleCodeScanningDetailed from) {
        return new GitHubRepositoryRuleCodeScanningDetailedBuilder()
                .type(from.type())
                .parameters(from.parameters())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleCodeScanningDetailedBuilder type(final GitHubRepositoryRuleCodeScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningDetailedBuilder parameters(final GitHubRepositoryRuleCodeScanningParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleCodeScanningDetailed build() {
        return new GitHubRepositoryRuleCodeScanningDetailed(type, parameters, rulesetSourceType, rulesetSource, rulesetId);
    }
}
