package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListProvisionedIdentitiesEnterpriseFilterBuilder {

    private String filter;

    private GitHubListProvisionedIdentitiesEnterpriseFilterBuilder() {}

    public static GitHubListProvisionedIdentitiesEnterpriseFilterBuilder builder() {
        return new GitHubListProvisionedIdentitiesEnterpriseFilterBuilder();
    }

    public static GitHubListProvisionedIdentitiesEnterpriseFilterBuilder builder(final GitHubListProvisionedIdentitiesEnterpriseFilter from) {
        return new GitHubListProvisionedIdentitiesEnterpriseFilterBuilder()
                .filter(from.filter());
    }

    public GitHubListProvisionedIdentitiesEnterpriseFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListProvisionedIdentitiesEnterpriseFilter build() {
        return new GitHubListProvisionedIdentitiesEnterpriseFilter(filter);
    }
}
