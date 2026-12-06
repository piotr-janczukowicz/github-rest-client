package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubServerStatisticsGheStatsBuilder {

    private GitHubServerStatisticsGheStatsComments comments;
    private GitHubServerStatisticsGheStatsGists gists;
    private GitHubServerStatisticsGheStatsHooks hooks;
    private GitHubServerStatisticsGheStatsIssues issues;
    private GitHubServerStatisticsGheStatsMilestones milestones;
    private GitHubServerStatisticsGheStatsOrgs orgs;
    private GitHubServerStatisticsGheStatsPages pages;
    private GitHubServerStatisticsGheStatsPulls pulls;
    private GitHubServerStatisticsGheStatsRepos repos;
    private GitHubServerStatisticsGheStatsUsers users;

    private GitHubServerStatisticsGheStatsBuilder() {}

    public static GitHubServerStatisticsGheStatsBuilder builder() {
        return new GitHubServerStatisticsGheStatsBuilder();
    }

    public static GitHubServerStatisticsGheStatsBuilder builder(final GitHubServerStatisticsGheStats from) {
        return new GitHubServerStatisticsGheStatsBuilder()
                .comments(from.comments())
                .gists(from.gists())
                .hooks(from.hooks())
                .issues(from.issues())
                .milestones(from.milestones())
                .orgs(from.orgs())
                .pages(from.pages())
                .pulls(from.pulls())
                .repos(from.repos())
                .users(from.users());
    }

    public GitHubServerStatisticsGheStatsBuilder comments(final GitHubServerStatisticsGheStatsComments comments) {
        this.comments = comments;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder gists(final GitHubServerStatisticsGheStatsGists gists) {
        this.gists = gists;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder hooks(final GitHubServerStatisticsGheStatsHooks hooks) {
        this.hooks = hooks;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder issues(final GitHubServerStatisticsGheStatsIssues issues) {
        this.issues = issues;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder milestones(final GitHubServerStatisticsGheStatsMilestones milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder orgs(final GitHubServerStatisticsGheStatsOrgs orgs) {
        this.orgs = orgs;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder pages(final GitHubServerStatisticsGheStatsPages pages) {
        this.pages = pages;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder pulls(final GitHubServerStatisticsGheStatsPulls pulls) {
        this.pulls = pulls;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder repos(final GitHubServerStatisticsGheStatsRepos repos) {
        this.repos = repos;
        return this;
    }

    public GitHubServerStatisticsGheStatsBuilder users(final GitHubServerStatisticsGheStatsUsers users) {
        this.users = users;
        return this;
    }

    public GitHubServerStatisticsGheStats build() {
        return new GitHubServerStatisticsGheStats(comments, gists, hooks, issues, milestones, orgs, pages, pulls, repos, users);
    }
}
