package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleLicenseComplianceScanningType;

@Generated
public final class GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder {

    private GitHubRepositoryRuleLicenseComplianceScanningType type;
    private GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType;
    private String rulesetSource;
    private Long rulesetId;

    private GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder() {}

    public static GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder builder() {
        return new GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder();
    }

    public static GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder builder(final GitHubRepositoryRuleLicenseComplianceScanningDetailed from) {
        return new GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder()
                .type(from.type())
                .rulesetSourceType(from.rulesetSourceType())
                .rulesetSource(from.rulesetSource())
                .rulesetId(from.rulesetId());
    }

    public GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder type(final GitHubRepositoryRuleLicenseComplianceScanningType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder rulesetSourceType(final GitHubRepositoryRuleRulesetInfoSourceType rulesetSourceType) {
        this.rulesetSourceType = rulesetSourceType;
        return this;
    }

    public GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder rulesetSource(final String rulesetSource) {
        this.rulesetSource = rulesetSource;
        return this;
    }

    public GitHubRepositoryRuleLicenseComplianceScanningDetailedBuilder rulesetId(final Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }

    public GitHubRepositoryRuleLicenseComplianceScanningDetailed build() {
        return new GitHubRepositoryRuleLicenseComplianceScanningDetailed(type, rulesetSourceType, rulesetSource, rulesetId);
    }
}
