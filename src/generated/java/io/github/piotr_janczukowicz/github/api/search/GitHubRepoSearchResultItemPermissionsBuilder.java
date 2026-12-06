package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepoSearchResultItemPermissionsBuilder {

    private boolean admin;
    private Boolean maintain;
    private boolean push;
    private Boolean triage;
    private boolean pull;

    private GitHubRepoSearchResultItemPermissionsBuilder() {}

    public static GitHubRepoSearchResultItemPermissionsBuilder builder() {
        return new GitHubRepoSearchResultItemPermissionsBuilder();
    }

    public static GitHubRepoSearchResultItemPermissionsBuilder builder(final GitHubRepoSearchResultItemPermissions from) {
        return new GitHubRepoSearchResultItemPermissionsBuilder()
                .admin(from.admin())
                .maintain(from.maintain())
                .push(from.push())
                .triage(from.triage())
                .pull(from.pull());
    }

    public GitHubRepoSearchResultItemPermissionsBuilder admin(final boolean admin) {
        this.admin = admin;
        return this;
    }

    public GitHubRepoSearchResultItemPermissionsBuilder maintain(final Boolean maintain) {
        this.maintain = maintain;
        return this;
    }

    public GitHubRepoSearchResultItemPermissionsBuilder push(final boolean push) {
        this.push = push;
        return this;
    }

    public GitHubRepoSearchResultItemPermissionsBuilder triage(final Boolean triage) {
        this.triage = triage;
        return this;
    }

    public GitHubRepoSearchResultItemPermissionsBuilder pull(final boolean pull) {
        this.pull = pull;
        return this;
    }

    public GitHubRepoSearchResultItemPermissions build() {
        return new GitHubRepoSearchResultItemPermissions(admin, maintain, push, triage, pull);
    }
}
