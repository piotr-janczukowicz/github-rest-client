package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestReviewCommentEventCommentBuilder {

    private long id;
    private String nodeId;
    private String url;
    private Long pullRequestReviewId;
    private String diffHunk;
    private String path;
    private Integer position;
    private Integer originalPosition;
    private String subjectType;
    private String commitId;
    private GitHubPullRequestReviewCommentEventCommentUser user;
    private String body;
    private Instant createdAt;
    private Instant updatedAt;
    private String htmlUrl;
    private String pullRequestUrl;
    private GitHubPullRequestReviewCommentEventCommentLinks links;
    private String originalCommitId;
    private GitHubPullRequestReviewCommentEventCommentReactions reactions;
    private Long inReplyToId;
    private String authorAssociation;
    private Integer startLine;
    private Integer originalStartLine;
    private String startSide;
    private Integer line;
    private Integer originalLine;
    private String side;

    private GitHubPullRequestReviewCommentEventCommentBuilder() {}

    public static GitHubPullRequestReviewCommentEventCommentBuilder builder() {
        return new GitHubPullRequestReviewCommentEventCommentBuilder();
    }

    public static GitHubPullRequestReviewCommentEventCommentBuilder builder(final GitHubPullRequestReviewCommentEventComment from) {
        return new GitHubPullRequestReviewCommentEventCommentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .pullRequestReviewId(from.pullRequestReviewId())
                .diffHunk(from.diffHunk())
                .path(from.path())
                .position(from.position())
                .originalPosition(from.originalPosition())
                .subjectType(from.subjectType())
                .commitId(from.commitId())
                .user(from.user())
                .body(from.body())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .htmlUrl(from.htmlUrl())
                .pullRequestUrl(from.pullRequestUrl())
                .links(from.links())
                .originalCommitId(from.originalCommitId())
                .reactions(from.reactions())
                .inReplyToId(from.inReplyToId())
                .authorAssociation(from.authorAssociation())
                .startLine(from.startLine())
                .originalStartLine(from.originalStartLine())
                .startSide(from.startSide())
                .line(from.line())
                .originalLine(from.originalLine())
                .side(from.side());
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder originalPosition(final Integer originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder subjectType(final String subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder user(final GitHubPullRequestReviewCommentEventCommentUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder links(final GitHubPullRequestReviewCommentEventCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder reactions(final GitHubPullRequestReviewCommentEventCommentReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder authorAssociation(final String authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder startSide(final String startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder originalLine(final Integer originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubPullRequestReviewCommentEventCommentBuilder side(final String side) {
        this.side = side;
        return this;
    }

    public GitHubPullRequestReviewCommentEventComment build() {
        return new GitHubPullRequestReviewCommentEventComment(id, nodeId, url, pullRequestReviewId, diffHunk, path, position, originalPosition, subjectType, commitId, user, body, createdAt, updatedAt, htmlUrl, pullRequestUrl, links, originalCommitId, reactions, inReplyToId, authorAssociation, startLine, originalStartLine, startSide, line, originalLine, side);
    }
}
