package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBranchProtectionRestrictionsBuilder {

    private List<String> users;
    private List<String> teams;
    private List<String> apps;

    private GitHubUpdateBranchProtectionRestrictionsBuilder() {}

    public static GitHubUpdateBranchProtectionRestrictionsBuilder builder() {
        return new GitHubUpdateBranchProtectionRestrictionsBuilder();
    }

    public static GitHubUpdateBranchProtectionRestrictionsBuilder builder(final GitHubUpdateBranchProtectionRestrictions from) {
        return new GitHubUpdateBranchProtectionRestrictionsBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubUpdateBranchProtectionRestrictionsBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubUpdateBranchProtectionRestrictionsBuilder teams(final List<String> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubUpdateBranchProtectionRestrictionsBuilder apps(final List<String> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubUpdateBranchProtectionRestrictions build() {
        return new GitHubUpdateBranchProtectionRestrictions(users, teams, apps);
    }
}
