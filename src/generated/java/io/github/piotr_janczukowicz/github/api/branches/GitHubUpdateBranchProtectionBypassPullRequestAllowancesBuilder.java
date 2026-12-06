package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder {

    private List<String> users;
    private List<String> teams;
    private List<String> apps;

    private GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder() {}

    public static GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder builder() {
        return new GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder();
    }

    public static GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder builder(final GitHubUpdateBranchProtectionBypassPullRequestAllowances from) {
        return new GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder teams(final List<String> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder apps(final List<String> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubUpdateBranchProtectionBypassPullRequestAllowances build() {
        return new GitHubUpdateBranchProtectionBypassPullRequestAllowances(users, teams, apps);
    }
}
