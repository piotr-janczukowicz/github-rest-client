package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationFineGrainedPermissionBuilder {

    private String name;
    private String description;

    private GitHubOrganizationFineGrainedPermissionBuilder() {}

    public static GitHubOrganizationFineGrainedPermissionBuilder builder() {
        return new GitHubOrganizationFineGrainedPermissionBuilder();
    }

    public static GitHubOrganizationFineGrainedPermissionBuilder builder(final GitHubOrganizationFineGrainedPermission from) {
        return new GitHubOrganizationFineGrainedPermissionBuilder()
                .name(from.name())
                .description(from.description());
    }

    public GitHubOrganizationFineGrainedPermissionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationFineGrainedPermissionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubOrganizationFineGrainedPermission build() {
        return new GitHubOrganizationFineGrainedPermission(name, description);
    }
}
