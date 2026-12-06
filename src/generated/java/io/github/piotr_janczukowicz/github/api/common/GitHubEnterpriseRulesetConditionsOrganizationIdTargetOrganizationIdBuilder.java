package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder {

    private List<Long> organizationIds;

    private GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder()
                .organizationIds(from.organizationIds());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder organizationIds(final List<Long> organizationIds) {
        this.organizationIds = organizationIds;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId(organizationIds);
    }
}
