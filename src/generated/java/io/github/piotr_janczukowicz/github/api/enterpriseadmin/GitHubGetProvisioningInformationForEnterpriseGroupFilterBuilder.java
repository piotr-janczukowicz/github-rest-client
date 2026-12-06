package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder {

    private String excludedAttributes;

    private GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder() {}

    public static GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder builder() {
        return new GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder();
    }

    public static GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder builder(final GitHubGetProvisioningInformationForEnterpriseGroupFilter from) {
        return new GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder()
                .excludedAttributes(from.excludedAttributes());
    }

    public GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder excludedAttributes(final String excludedAttributes) {
        this.excludedAttributes = excludedAttributes;
        return this;
    }

    public GitHubGetProvisioningInformationForEnterpriseGroupFilter build() {
        return new GitHubGetProvisioningInformationForEnterpriseGroupFilter(excludedAttributes);
    }
}
