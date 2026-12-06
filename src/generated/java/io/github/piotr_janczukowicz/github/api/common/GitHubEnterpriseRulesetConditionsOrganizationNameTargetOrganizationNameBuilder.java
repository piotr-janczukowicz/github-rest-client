package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder {

    private List<String> include;
    private List<String> exclude;

    private GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder()
                .include(from.include())
                .exclude(from.exclude());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder include(final List<String> include) {
        this.include = include;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationNameBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationNameTargetOrganizationName(include, exclude);
    }
}
