package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOverviewBuilder {

    private GitHubEnterpriseRepositoryOverview repos;
    private GitHubEnterpriseHookOverview hooks;
    private GitHubEnterpriseOverviewPages pages;
    private GitHubEnterpriseOrganizationOverview orgs;
    private GitHubEnterpriseUserOverview users;
    private GitHubEnterprisePullRequestOverview pulls;
    private GitHubEnterpriseIssueOverview issues;
    private GitHubEnterpriseMilestoneOverview milestones;
    private GitHubEnterpriseGistOverview gists;
    private GitHubEnterpriseCommentOverview comments;

    private GitHubEnterpriseOverviewBuilder() {}

    public static GitHubEnterpriseOverviewBuilder builder() {
        return new GitHubEnterpriseOverviewBuilder();
    }

    public static GitHubEnterpriseOverviewBuilder builder(final GitHubEnterpriseOverview from) {
        return new GitHubEnterpriseOverviewBuilder()
                .repos(from.repos())
                .hooks(from.hooks())
                .pages(from.pages())
                .orgs(from.orgs())
                .users(from.users())
                .pulls(from.pulls())
                .issues(from.issues())
                .milestones(from.milestones())
                .gists(from.gists())
                .comments(from.comments());
    }

    public GitHubEnterpriseOverviewBuilder repos(final GitHubEnterpriseRepositoryOverview repos) {
        this.repos = repos;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder hooks(final GitHubEnterpriseHookOverview hooks) {
        this.hooks = hooks;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder pages(final GitHubEnterpriseOverviewPages pages) {
        this.pages = pages;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder orgs(final GitHubEnterpriseOrganizationOverview orgs) {
        this.orgs = orgs;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder users(final GitHubEnterpriseUserOverview users) {
        this.users = users;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder pulls(final GitHubEnterprisePullRequestOverview pulls) {
        this.pulls = pulls;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder issues(final GitHubEnterpriseIssueOverview issues) {
        this.issues = issues;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder milestones(final GitHubEnterpriseMilestoneOverview milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder gists(final GitHubEnterpriseGistOverview gists) {
        this.gists = gists;
        return this;
    }

    public GitHubEnterpriseOverviewBuilder comments(final GitHubEnterpriseCommentOverview comments) {
        this.comments = comments;
        return this;
    }

    public GitHubEnterpriseOverview build() {
        return new GitHubEnterpriseOverview(repos, hooks, pages, orgs, users, pulls, issues, milestones, gists, comments);
    }
}
