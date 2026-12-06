package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;

@Generated
public final class GitHubCreateReviewCommentPayloadBuilder {

    private String body;
    private String commitId;
    private String path;
    private Integer position;
    private GitHubPullRequestReviewCommentSide side;
    private Integer line;
    private Integer startLine;
    private GitHubPullRequestReviewCommentStartSide startSide;
    private Long inReplyTo;
    private GitHubPullRequestReviewCommentSubjectType subjectType;

    private GitHubCreateReviewCommentPayloadBuilder() {}

    public static GitHubCreateReviewCommentPayloadBuilder builder() {
        return new GitHubCreateReviewCommentPayloadBuilder();
    }

    public static GitHubCreateReviewCommentPayloadBuilder builder(final GitHubCreateReviewCommentPayload from) {
        return new GitHubCreateReviewCommentPayloadBuilder()
                .body(from.body())
                .commitId(from.commitId())
                .path(from.path())
                .position(from.position())
                .side(from.side())
                .line(from.line())
                .startLine(from.startLine())
                .startSide(from.startSide())
                .inReplyTo(from.inReplyTo())
                .subjectType(from.subjectType());
    }

    public GitHubCreateReviewCommentPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder side(final GitHubPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder startSide(final GitHubPullRequestReviewCommentStartSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder inReplyTo(final Long inReplyTo) {
        this.inReplyTo = inReplyTo;
        return this;
    }

    public GitHubCreateReviewCommentPayloadBuilder subjectType(final GitHubPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubCreateReviewCommentPayload build() {
        return new GitHubCreateReviewCommentPayload(body, commitId, path, position, side, line, startLine, startSide, inReplyTo, subjectType);
    }
}
