package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder {

    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty;

    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder()
                .organizationProperty(from.organizationProperty());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder organizationProperty(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty organizationProperty) {
        this.organizationProperty = organizationProperty;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTarget(organizationProperty);
    }
}
