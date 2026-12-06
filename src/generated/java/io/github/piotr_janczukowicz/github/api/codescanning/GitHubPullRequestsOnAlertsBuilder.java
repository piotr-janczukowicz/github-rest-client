package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import java.time.Instant;

@Generated
public final class GitHubPullRequestsOnAlertsBuilder {

    private int number;
    private long id;
    private GitHubSimpleRepository repository;
    private String title;
    private GitHubPullRequestsOnAlertsState state;
    private Instant mergedAt;
    private String htmlUrl;
    private String url;
    private boolean draft;

    private GitHubPullRequestsOnAlertsBuilder() {}

    public static GitHubPullRequestsOnAlertsBuilder builder() {
        return new GitHubPullRequestsOnAlertsBuilder();
    }

    public static GitHubPullRequestsOnAlertsBuilder builder(final GitHubPullRequestsOnAlerts from) {
        return new GitHubPullRequestsOnAlertsBuilder()
                .number(from.number())
                .id(from.id())
                .repository(from.repository())
                .title(from.title())
                .state(from.state())
                .mergedAt(from.mergedAt())
                .htmlUrl(from.htmlUrl())
                .url(from.url())
                .draft(from.draft());
    }

    public GitHubPullRequestsOnAlertsBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder state(final GitHubPullRequestsOnAlertsState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestsOnAlertsBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestsOnAlerts build() {
        return new GitHubPullRequestsOnAlerts(number, id, repository, title, state, mergedAt, htmlUrl, url, draft);
    }
}
