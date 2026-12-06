package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimalRef;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPullRequestStackPullRequestBuilder {

    private long id;
    private int number;
    private String url;
    private GitHubPullRequestMinimalRef head;
    private GitHubPullRequestMinimalRef base;
    private String nodeId;
    private String title;
    private GitHubPullRequestStackState state;
    private Instant mergedAt;
    private boolean draft;
    private String htmlUrl;
    private GitHubSimpleUser user;

    private GitHubPullRequestStackPullRequestBuilder() {}

    public static GitHubPullRequestStackPullRequestBuilder builder() {
        return new GitHubPullRequestStackPullRequestBuilder();
    }

    public static GitHubPullRequestStackPullRequestBuilder builder(final GitHubPullRequestStackPullRequest from) {
        return new GitHubPullRequestStackPullRequestBuilder()
                .id(from.id())
                .number(from.number())
                .url(from.url())
                .head(from.head())
                .base(from.base())
                .nodeId(from.nodeId())
                .title(from.title())
                .state(from.state())
                .mergedAt(from.mergedAt())
                .draft(from.draft())
                .htmlUrl(from.htmlUrl())
                .user(from.user());
    }

    public GitHubPullRequestStackPullRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder head(final GitHubPullRequestMinimalRef head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder base(final GitHubPullRequestMinimalRef base) {
        this.base = base;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder state(final GitHubPullRequestStackState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestStackPullRequestBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestStackPullRequest build() {
        return new GitHubPullRequestStackPullRequest(id, number, url, head, base, nodeId, title, state, mergedAt, draft, htmlUrl, user);
    }
}
