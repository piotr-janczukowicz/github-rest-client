package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder {

    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId;

    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationIdTarget from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder()
                .organizationId(from.organizationId());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationIdTargetBuilder organizationId(final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationIdTarget build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTarget(organizationId);
    }
}
