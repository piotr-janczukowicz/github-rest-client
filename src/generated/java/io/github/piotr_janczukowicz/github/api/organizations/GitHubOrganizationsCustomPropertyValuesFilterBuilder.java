package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsCustomPropertyValuesFilterBuilder {

    private String repositoryQuery;

    private GitHubOrganizationsCustomPropertyValuesFilterBuilder() {}

    public static GitHubOrganizationsCustomPropertyValuesFilterBuilder builder() {
        return new GitHubOrganizationsCustomPropertyValuesFilterBuilder();
    }

    public static GitHubOrganizationsCustomPropertyValuesFilterBuilder builder(final GitHubOrganizationsCustomPropertyValuesFilter from) {
        return new GitHubOrganizationsCustomPropertyValuesFilterBuilder()
                .repositoryQuery(from.repositoryQuery());
    }

    public GitHubOrganizationsCustomPropertyValuesFilterBuilder repositoryQuery(final String repositoryQuery) {
        this.repositoryQuery = repositoryQuery;
        return this;
    }

    public GitHubOrganizationsCustomPropertyValuesFilter build() {
        return new GitHubOrganizationsCustomPropertyValuesFilter(repositoryQuery);
    }
}
