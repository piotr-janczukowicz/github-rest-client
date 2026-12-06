package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubProtectedBranchBypassPullRequestAllowancesBuilder {

    private List<GitHubSimpleUser> users;
    private List<GitHubTeam> teams;
    private List<@Nullable GitHubIntegration> apps;

    private GitHubProtectedBranchBypassPullRequestAllowancesBuilder() {}

    public static GitHubProtectedBranchBypassPullRequestAllowancesBuilder builder() {
        return new GitHubProtectedBranchBypassPullRequestAllowancesBuilder();
    }

    public static GitHubProtectedBranchBypassPullRequestAllowancesBuilder builder(final GitHubProtectedBranchBypassPullRequestAllowances from) {
        return new GitHubProtectedBranchBypassPullRequestAllowancesBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubProtectedBranchBypassPullRequestAllowancesBuilder users(final List<GitHubSimpleUser> users) {
        this.users = users;
        return this;
    }

    public GitHubProtectedBranchBypassPullRequestAllowancesBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubProtectedBranchBypassPullRequestAllowancesBuilder apps(final List<@Nullable GitHubIntegration> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubProtectedBranchBypassPullRequestAllowances build() {
        return new GitHubProtectedBranchBypassPullRequestAllowances(users, teams, apps);
    }
}
