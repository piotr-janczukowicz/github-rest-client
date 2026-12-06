package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder {

    private List<GitHubSimpleUser> users;
    private List<GitHubTeam> teams;
    private List<@Nullable GitHubIntegration> apps;

    private GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder() {}

    public static GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder builder() {
        return new GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder();
    }

    public static GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder builder(final GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances from) {
        return new GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder users(final List<GitHubSimpleUser> users) {
        this.users = users;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowancesBuilder apps(final List<@Nullable GitHubIntegration> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances build() {
        return new GitHubProtectedBranchPullRequestReviewBypassPullRequestAllowances(users, teams, apps);
    }
}
