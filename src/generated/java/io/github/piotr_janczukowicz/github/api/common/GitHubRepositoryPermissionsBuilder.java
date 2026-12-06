package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryPermissionsBuilder {

    private Boolean pull;
    private Boolean triage;
    private Boolean push;
    private Boolean maintain;
    private Boolean admin;

    private GitHubRepositoryPermissionsBuilder() {}

    public static GitHubRepositoryPermissionsBuilder builder() {
        return new GitHubRepositoryPermissionsBuilder();
    }

    public static GitHubRepositoryPermissionsBuilder builder(final GitHubRepositoryPermissions from) {
        return new GitHubRepositoryPermissionsBuilder()
                .pull(from.pull())
                .triage(from.triage())
                .push(from.push())
                .maintain(from.maintain())
                .admin(from.admin());
    }

    public GitHubRepositoryPermissionsBuilder pull(final Boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubRepositoryPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubRepositoryPermissionsBuilder push(final Boolean push) {
        this.push = push;
        return this;
    }

    public GitHubRepositoryPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubRepositoryPermissionsBuilder admin(final Boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubRepositoryPermissions build() {
        return new GitHubRepositoryPermissions(pull, triage, push, maintain, admin);
    }
}
