package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamRepositoryPermissionsBuilder {

    private boolean admin;
    private boolean pull;
    private Boolean triage;
    private boolean push;
    private Boolean maintain;

    private GitHubTeamRepositoryPermissionsBuilder() {}

    public static GitHubTeamRepositoryPermissionsBuilder builder() {
        return new GitHubTeamRepositoryPermissionsBuilder();
    }

    public static GitHubTeamRepositoryPermissionsBuilder builder(final GitHubTeamRepositoryPermissions from) {
        return new GitHubTeamRepositoryPermissionsBuilder()
                .admin(from.admin())
                .pull(from.pull())
                .triage(from.triage())
                .push(from.push())
                .maintain(from.maintain());
    }

    public GitHubTeamRepositoryPermissionsBuilder admin(final boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubTeamRepositoryPermissionsBuilder pull(final boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubTeamRepositoryPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubTeamRepositoryPermissionsBuilder push(final boolean push) {
        this.push = push;
        return this;
    }

    public GitHubTeamRepositoryPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubTeamRepositoryPermissions build() {
        return new GitHubTeamRepositoryPermissions(admin, pull, triage, push, maintain);
    }
}
