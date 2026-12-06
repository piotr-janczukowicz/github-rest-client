package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCollaboratorPermissionsBuilder {

    private boolean pull;
    private Boolean triage;
    private boolean push;
    private Boolean maintain;
    private boolean admin;

    private GitHubCollaboratorPermissionsBuilder() {}

    public static GitHubCollaboratorPermissionsBuilder builder() {
        return new GitHubCollaboratorPermissionsBuilder();
    }

    public static GitHubCollaboratorPermissionsBuilder builder(final GitHubCollaboratorPermissions from) {
        return new GitHubCollaboratorPermissionsBuilder()
                .pull(from.pull())
                .triage(from.triage())
                .push(from.push())
                .maintain(from.maintain())
                .admin(from.admin());
    }

    public GitHubCollaboratorPermissionsBuilder pull(final boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubCollaboratorPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubCollaboratorPermissionsBuilder push(final boolean push) {
        this.push = push;
        return this;
    }

    public GitHubCollaboratorPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubCollaboratorPermissionsBuilder admin(final boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubCollaboratorPermissions build() {
        return new GitHubCollaboratorPermissions(pull, triage, push, maintain, admin);
    }
}
