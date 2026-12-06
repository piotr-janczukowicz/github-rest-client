package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGollumEventPageBuilder {

    private String pageName;
    private String title;
    private String summary;
    private String action;
    private String sha;
    private String htmlUrl;

    private GitHubGollumEventPageBuilder() {}

    public static GitHubGollumEventPageBuilder builder() {
        return new GitHubGollumEventPageBuilder();
    }

    public static GitHubGollumEventPageBuilder builder(final GitHubGollumEventPage from) {
        return new GitHubGollumEventPageBuilder()
                .pageName(from.pageName())
                .title(from.title())
                .summary(from.summary())
                .action(from.action())
                .sha(from.sha())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubGollumEventPageBuilder pageName(final String pageName) {
        this.pageName = pageName;
        return this;
    }

    public GitHubGollumEventPageBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubGollumEventPageBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubGollumEventPageBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubGollumEventPageBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGollumEventPageBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGollumEventPage build() {
        return new GitHubGollumEventPage(pageName, title, summary, action, sha, htmlUrl);
    }
}
