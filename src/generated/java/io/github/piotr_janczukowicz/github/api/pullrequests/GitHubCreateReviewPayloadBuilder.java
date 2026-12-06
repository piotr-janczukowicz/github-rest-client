package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateReviewPayloadBuilder {

    private String commitId;
    private String body;
    private GitHubPullRequestReviewEvent event;
    private List<GitHubCreateReviewCommentItemPayload> comments;

    private GitHubCreateReviewPayloadBuilder() {}

    public static GitHubCreateReviewPayloadBuilder builder() {
        return new GitHubCreateReviewPayloadBuilder();
    }

    public static GitHubCreateReviewPayloadBuilder builder(final GitHubCreateReviewPayload from) {
        return new GitHubCreateReviewPayloadBuilder()
                .commitId(from.commitId())
                .body(from.body())
                .event(from.event())
                .comments(from.comments());
    }

    public GitHubCreateReviewPayloadBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubCreateReviewPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateReviewPayloadBuilder event(final GitHubPullRequestReviewEvent event) {
        this.event = event;
        return this;
    }

    public GitHubCreateReviewPayloadBuilder comments(final List<GitHubCreateReviewCommentItemPayload> comments) {
        this.comments = comments;
        return this;
    }

    public GitHubCreateReviewPayload build() {
        return new GitHubCreateReviewPayload(commitId, body, event, comments);
    }
}
