package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder {

    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName;

    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationNameTarget from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder()
                .organizationName(from.organizationName());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder organizationName(final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName organizationName) {
        this.organizationName = organizationName;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationNameTarget build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTarget(organizationName);
    }
}
