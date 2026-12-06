package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder {

    private List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> include;
    private List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> exclude;

    private GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder include(final List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> include) {
        this.include = include;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder exclude(final List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty(include, exclude);
    }
}
