package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder {

    private List<GitHubSimpleUser> users;
    private List<GitHubTeam> teams;
    private List<@Nullable GitHubIntegration> apps;
    private String url;
    private String usersUrl;
    private String teamsUrl;

    private GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder() {}

    public static GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder builder() {
        return new GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder();
    }

    public static GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder builder(final GitHubProtectedBranchPullRequestReviewDismissalRestrictions from) {
        return new GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder()
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps())
                .url(from.url())
                .usersUrl(from.usersUrl())
                .teamsUrl(from.teamsUrl());
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder users(final List<GitHubSimpleUser> users) {
        this.users = users;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder apps(final List<@Nullable GitHubIntegration> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder usersUrl(final String usersUrl) {
        this.usersUrl = usersUrl;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictionsBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubProtectedBranchPullRequestReviewDismissalRestrictions build() {
        return new GitHubProtectedBranchPullRequestReviewDismissalRestrictions(users, teams, apps, url, usersUrl, teamsUrl);
    }
}
