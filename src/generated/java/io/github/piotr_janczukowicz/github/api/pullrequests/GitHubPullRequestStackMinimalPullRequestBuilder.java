package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestStackMinimalPullRequestBuilder {

    private int number;
    private GitHubPullRequestStackState state;
    private boolean draft;
    private Instant mergedAt;
    private GitHubPullRequestStackMinimalPullRequestHead head;

    private GitHubPullRequestStackMinimalPullRequestBuilder() {}

    public static GitHubPullRequestStackMinimalPullRequestBuilder builder() {
        return new GitHubPullRequestStackMinimalPullRequestBuilder();
    }

    public static GitHubPullRequestStackMinimalPullRequestBuilder builder(final GitHubPullRequestStackMinimalPullRequest from) {
        return new GitHubPullRequestStackMinimalPullRequestBuilder()
                .number(from.number())
                .state(from.state())
                .draft(from.draft())
                .mergedAt(from.mergedAt())
                .head(from.head());
    }

    public GitHubPullRequestStackMinimalPullRequestBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestBuilder state(final GitHubPullRequestStackState state) {
        this.state = state;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestBuilder draft(final boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestBuilder mergedAt(final Instant mergedAt) {
        this.mergedAt = mergedAt;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestBuilder head(final GitHubPullRequestStackMinimalPullRequestHead head) {
        this.head = head;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequest build() {
        return new GitHubPullRequestStackMinimalPullRequest(number, state, draft, mergedAt, head);
    }
}
