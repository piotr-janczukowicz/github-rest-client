package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryFineGrainedPermissionBuilder {

    private String name;
    private String description;

    private GitHubRepositoryFineGrainedPermissionBuilder() {}

    public static GitHubRepositoryFineGrainedPermissionBuilder builder() {
        return new GitHubRepositoryFineGrainedPermissionBuilder();
    }

    public static GitHubRepositoryFineGrainedPermissionBuilder builder(final GitHubRepositoryFineGrainedPermission from) {
        return new GitHubRepositoryFineGrainedPermissionBuilder()
                .name(from.name())
                .description(from.description());
    }

    public GitHubRepositoryFineGrainedPermissionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryFineGrainedPermissionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubRepositoryFineGrainedPermission build() {
        return new GitHubRepositoryFineGrainedPermission(name, description);
    }
}
