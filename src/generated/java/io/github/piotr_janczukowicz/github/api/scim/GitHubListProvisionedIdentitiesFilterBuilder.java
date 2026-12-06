package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListProvisionedIdentitiesFilterBuilder {

    private String filter;

    private GitHubListProvisionedIdentitiesFilterBuilder() {}

    public static GitHubListProvisionedIdentitiesFilterBuilder builder() {
        return new GitHubListProvisionedIdentitiesFilterBuilder();
    }

    public static GitHubListProvisionedIdentitiesFilterBuilder builder(final GitHubListProvisionedIdentitiesFilter from) {
        return new GitHubListProvisionedIdentitiesFilterBuilder()
                .filter(from.filter());
    }

    public GitHubListProvisionedIdentitiesFilterBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListProvisionedIdentitiesFilter build() {
        return new GitHubListProvisionedIdentitiesFilter(filter);
    }
}
