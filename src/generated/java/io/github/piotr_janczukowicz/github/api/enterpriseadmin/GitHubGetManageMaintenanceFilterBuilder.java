package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetManageMaintenanceFilterBuilder {

    private String uuid;
    private String clusterRoles;

    private GitHubGetManageMaintenanceFilterBuilder() {}

    public static GitHubGetManageMaintenanceFilterBuilder builder() {
        return new GitHubGetManageMaintenanceFilterBuilder();
    }

    public static GitHubGetManageMaintenanceFilterBuilder builder(final GitHubGetManageMaintenanceFilter from) {
        return new GitHubGetManageMaintenanceFilterBuilder()
                .uuid(from.uuid())
                .clusterRoles(from.clusterRoles());
    }

    public GitHubGetManageMaintenanceFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetManageMaintenanceFilterBuilder clusterRoles(final String clusterRoles) {
        this.clusterRoles = clusterRoles;
        return this;
    }

    public GitHubGetManageMaintenanceFilter build() {
        return new GitHubGetManageMaintenanceFilter(uuid, clusterRoles);
    }
}
