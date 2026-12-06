package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListCustomRepoRolesResponseBuilder {

    private Integer totalCount;
    private List<GitHubOrganizationCustomRepositoryRole> customRoles;

    private GitHubListCustomRepoRolesResponseBuilder() {}

    public static GitHubListCustomRepoRolesResponseBuilder builder() {
        return new GitHubListCustomRepoRolesResponseBuilder();
    }

    public static GitHubListCustomRepoRolesResponseBuilder builder(final GitHubListCustomRepoRolesResponse from) {
        return new GitHubListCustomRepoRolesResponseBuilder()
                .totalCount(from.totalCount())
                .customRoles(from.customRoles());
    }

    public GitHubListCustomRepoRolesResponseBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListCustomRepoRolesResponseBuilder customRoles(final List<GitHubOrganizationCustomRepositoryRole> customRoles) {
        this.customRoles = customRoles;
        return this;
    }

    public GitHubListCustomRepoRolesResponse build() {
        return new GitHubListCustomRepoRolesResponse(totalCount, customRoles);
    }
}
