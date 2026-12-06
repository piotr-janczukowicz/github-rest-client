package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateReviewCommentItemPayloadBuilder {

    private String path;
    private Integer position;
    private String body;
    private Integer line;
    private String side;
    private Integer startLine;
    private String startSide;

    private GitHubCreateReviewCommentItemPayloadBuilder() {}

    public static GitHubCreateReviewCommentItemPayloadBuilder builder() {
        return new GitHubCreateReviewCommentItemPayloadBuilder();
    }

    public static GitHubCreateReviewCommentItemPayloadBuilder builder(final GitHubCreateReviewCommentItemPayload from) {
        return new GitHubCreateReviewCommentItemPayloadBuilder()
                .path(from.path())
                .position(from.position())
                .body(from.body())
                .line(from.line())
                .side(from.side())
                .startLine(from.startLine())
                .startSide(from.startSide());
    }

    public GitHubCreateReviewCommentItemPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder side(final String side) {
        this.side = side;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCreateReviewCommentItemPayloadBuilder startSide(final String startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubCreateReviewCommentItemPayload build() {
        return new GitHubCreateReviewCommentItemPayload(path, position, body, line, side, startLine, startSide);
    }
}
