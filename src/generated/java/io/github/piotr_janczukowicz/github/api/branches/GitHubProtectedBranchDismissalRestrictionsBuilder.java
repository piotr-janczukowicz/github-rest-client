package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubProtectedBranchDismissalRestrictionsBuilder {

    private String url;
    private String usersUrl;
    private String teamsUrl;
    private List<GitHubSimpleUser> users;
    private List<GitHubTeam> teams;
    private List<@Nullable GitHubIntegration> apps;

    private GitHubProtectedBranchDismissalRestrictionsBuilder() {}

    public static GitHubProtectedBranchDismissalRestrictionsBuilder builder() {
        return new GitHubProtectedBranchDismissalRestrictionsBuilder();
    }

    public static GitHubProtectedBranchDismissalRestrictionsBuilder builder(final GitHubProtectedBranchDismissalRestrictions from) {
        return new GitHubProtectedBranchDismissalRestrictionsBuilder()
                .url(from.url())
                .usersUrl(from.usersUrl())
                .teamsUrl(from.teamsUrl())
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder usersUrl(final String usersUrl) {
        this.usersUrl = usersUrl;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder users(final List<GitHubSimpleUser> users) {
        this.users = users;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictionsBuilder apps(final List<@Nullable GitHubIntegration> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubProtectedBranchDismissalRestrictions build() {
        return new GitHubProtectedBranchDismissalRestrictions(url, usersUrl, teamsUrl, users, teams, apps);
    }
}
