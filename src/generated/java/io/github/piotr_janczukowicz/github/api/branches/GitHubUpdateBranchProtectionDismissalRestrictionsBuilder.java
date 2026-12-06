package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBranchProtectionDismissalRestrictionsBuilder {

    private List<String> users;
    private List<String> teams;
    private List<String> apps;

    private GitHubUpdateBranchProtectionDismissalRestrictionsBuilder() {}

    public static GitHubUpdateBranchProtectionDismissalRestrictionsBuilder builder() {
        return new GitHubUpdateBranchProtectionDismissalRestrictionsBuilder();
    }

    public static GitHubUpdateBranchProtectionDismissalRestrictionsBuilder builder(final GitHubUpdateBranchProtectionDismissalRestrictions from) {
        return new GitHubUpdateBranchProtectionDismissalRestrictionsBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubUpdateBranchProtectionDismissalRestrictionsBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubUpdateBranchProtectionDismissalRestrictionsBuilder teams(final List<String> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubUpdateBranchProtectionDismissalRestrictionsBuilder apps(final List<String> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubUpdateBranchProtectionDismissalRestrictions build() {
        return new GitHubUpdateBranchProtectionDismissalRestrictions(users, teams, apps);
    }
}
