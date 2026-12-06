package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationRolesPageBuilder {

    private Integer totalCount;
    private List<GitHubOrganizationRole> roles;

    private GitHubOrganizationRolesPageBuilder() {}

    public static GitHubOrganizationRolesPageBuilder builder() {
        return new GitHubOrganizationRolesPageBuilder();
    }

    public static GitHubOrganizationRolesPageBuilder builder(final GitHubOrganizationRolesPage from) {
        return new GitHubOrganizationRolesPageBuilder()
                .totalCount(from.totalCount())
                .roles(from.roles());
    }

    public GitHubOrganizationRolesPageBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrganizationRolesPageBuilder roles(final List<GitHubOrganizationRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubOrganizationRolesPage build() {
        return new GitHubOrganizationRolesPage(totalCount, roles);
    }
}
