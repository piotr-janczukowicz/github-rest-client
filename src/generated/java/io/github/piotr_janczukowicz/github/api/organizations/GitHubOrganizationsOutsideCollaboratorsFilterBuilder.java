package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsOutsideCollaboratorsFilterBuilder {

    private GitHubOrganizationOutsideCollaboratorsKind filter;

    private GitHubOrganizationsOutsideCollaboratorsFilterBuilder() {}

    public static GitHubOrganizationsOutsideCollaboratorsFilterBuilder builder() {
        return new GitHubOrganizationsOutsideCollaboratorsFilterBuilder();
    }

    public static GitHubOrganizationsOutsideCollaboratorsFilterBuilder builder(final GitHubOrganizationsOutsideCollaboratorsFilter from) {
        return new GitHubOrganizationsOutsideCollaboratorsFilterBuilder()
                .filter(from.filter());
    }

    public GitHubOrganizationsOutsideCollaboratorsFilterBuilder filter(final GitHubOrganizationOutsideCollaboratorsKind filter) {
        this.filter = filter;
        return this;
    }

    public GitHubOrganizationsOutsideCollaboratorsFilter build() {
        return new GitHubOrganizationsOutsideCollaboratorsFilter(filter);
    }
}
