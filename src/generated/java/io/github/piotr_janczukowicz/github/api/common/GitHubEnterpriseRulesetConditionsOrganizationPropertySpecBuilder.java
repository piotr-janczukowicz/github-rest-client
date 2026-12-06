package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder {

    private String name;
    private List<String> propertyValues;

    private GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder() {}

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder builder() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder();
    }

    public static GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder builder(final GitHubEnterpriseRulesetConditionsOrganizationPropertySpec from) {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder()
                .name(from.name())
                .propertyValues(from.propertyValues());
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertySpecBuilder propertyValues(final List<String> propertyValues) {
        this.propertyValues = propertyValues;
        return this;
    }

    public GitHubEnterpriseRulesetConditionsOrganizationPropertySpec build() {
        return new GitHubEnterpriseRulesetConditionsOrganizationPropertySpec(name, propertyValues);
    }
}
