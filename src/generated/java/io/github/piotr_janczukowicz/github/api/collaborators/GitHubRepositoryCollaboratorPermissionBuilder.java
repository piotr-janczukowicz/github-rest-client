package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryCollaboratorPermissionBuilder {

    private String permission;
    private String roleName;
    private GitHubCollaborator user;

    private GitHubRepositoryCollaboratorPermissionBuilder() {}

    public static GitHubRepositoryCollaboratorPermissionBuilder builder() {
        return new GitHubRepositoryCollaboratorPermissionBuilder();
    }

    public static GitHubRepositoryCollaboratorPermissionBuilder builder(final GitHubRepositoryCollaboratorPermission from) {
        return new GitHubRepositoryCollaboratorPermissionBuilder()
                .permission(from.permission())
                .roleName(from.roleName())
                .user(from.user());
    }

    public GitHubRepositoryCollaboratorPermissionBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubRepositoryCollaboratorPermissionBuilder roleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }

    public GitHubRepositoryCollaboratorPermissionBuilder user(final GitHubCollaborator user) {
        this.user = user;
        return this;
    }

    public GitHubRepositoryCollaboratorPermission build() {
        return new GitHubRepositoryCollaboratorPermission(permission, roleName, user);
    }
}
