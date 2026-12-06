package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListProvisionedGroupsEnterpriseFilterBuilder {

    private String filter;
    private String excludedAttributes;

    private GitHubListProvisionedGroupsEnterpriseFilterBuilder() {}

    public static GitHubListProvisionedGroupsEnterpriseFilterBuilder builder() {
        return new GitHubListProvisionedGroupsEnterpriseFilterBuilder();
    }

    public static GitHubListProvisionedGroupsEnterpriseFilterBuilder builder(final GitHubListProvisionedGroupsEnterpriseFilter from) {
        return new GitHubListProvisionedGroupsEnterpriseFilterBuilder()
                .filter(from.filter())
                .excludedAttributes(from.excludedAttributes());
    }

    public GitHubListProvisionedGroupsEnterpriseFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListProvisionedGroupsEnterpriseFilterBuilder excludedAttributes(final String excludedAttributes) {
        this.excludedAttributes = excludedAttributes;
        return this;
    }

    public GitHubListProvisionedGroupsEnterpriseFilter build() {
        return new GitHubListProvisionedGroupsEnterpriseFilter(filter, excludedAttributes);
    }
}
