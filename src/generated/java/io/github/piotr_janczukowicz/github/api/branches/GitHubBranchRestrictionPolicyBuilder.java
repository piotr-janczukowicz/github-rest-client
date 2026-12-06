package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.util.List;

@Generated
public final class GitHubBranchRestrictionPolicyBuilder {

    private String url;
    private String usersUrl;
    private String teamsUrl;
    private String appsUrl;
    private List<GitHubBranchRestrictionPolicyUser> users;
    private List<GitHubTeam> teams;
    private List<GitHubBranchRestrictionPolicyApp> apps;

    private GitHubBranchRestrictionPolicyBuilder() {}

    public static GitHubBranchRestrictionPolicyBuilder builder() {
        return new GitHubBranchRestrictionPolicyBuilder();
    }

    public static GitHubBranchRestrictionPolicyBuilder builder(final GitHubBranchRestrictionPolicy from) {
        return new GitHubBranchRestrictionPolicyBuilder()
                .url(from.url())
                .usersUrl(from.usersUrl())
                .teamsUrl(from.teamsUrl())
                .appsUrl(from.appsUrl())
                .users(from.users())
                .teams(from.teams())
                .apps(from.apps());
    }

    public GitHubBranchRestrictionPolicyBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder usersUrl(final String usersUrl) {
        this.usersUrl = usersUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder appsUrl(final String appsUrl) {
        this.appsUrl = appsUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder users(final List<GitHubBranchRestrictionPolicyUser> users) {
        this.users = users;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder teams(final List<GitHubTeam> teams) {
        this.teams = teams;
        return this;
    }

    public GitHubBranchRestrictionPolicyBuilder apps(final List<GitHubBranchRestrictionPolicyApp> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubBranchRestrictionPolicy build() {
        return new GitHubBranchRestrictionPolicy(url, usersUrl, teamsUrl, appsUrl, users, teams, apps);
    }
}
