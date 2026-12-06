package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCommitCommentPayloadBuilder {

    private String body;
    private String path;
    private Integer position;
    private Integer line;

    private GitHubCreateCommitCommentPayloadBuilder() {}

    public static GitHubCreateCommitCommentPayloadBuilder builder() {
        return new GitHubCreateCommitCommentPayloadBuilder();
    }

    public static GitHubCreateCommitCommentPayloadBuilder builder(final GitHubCreateCommitCommentPayload from) {
        return new GitHubCreateCommitCommentPayloadBuilder()
                .body(from.body())
                .path(from.path())
                .position(from.position())
                .line(from.line());
    }

    public GitHubCreateCommitCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateCommitCommentPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateCommitCommentPayloadBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubCreateCommitCommentPayloadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubCreateCommitCommentPayload build() {
        return new GitHubCreateCommitCommentPayload(body, path, position, line);
    }
}
