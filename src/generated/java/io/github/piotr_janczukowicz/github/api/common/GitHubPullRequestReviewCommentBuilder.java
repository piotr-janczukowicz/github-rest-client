package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestReviewCommentBuilder {

    private Boolean isCopilotCodeReview;
    private GitHubPullRequestReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity;
    private List<GitHubPullRequestReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources;
    private String url;
    private Long pullRequestReviewId;
    private long id;
    private String nodeId;
    private String diffHunk;
    private String path;
    private Integer position;
    private Integer originalPosition;
    private String commitId;
    private String originalCommitId;
    private Long inReplyToId;
    private GitHubSimpleUser user;
    private String body;
    private Instant createdAt;
    private Instant updatedAt;
    private String htmlUrl;
    private String pullRequestUrl;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubPullRequestReviewCommentLinks links;
    private Integer startLine;
    private Integer originalStartLine;
    private GitHubPullRequestReviewCommentSide startSide;
    private Integer line;
    private Integer originalLine;
    private GitHubPullRequestReviewCommentSide side;
    private GitHubPullRequestReviewCommentSubjectType subjectType;
    private GitHubReactionRollup reactions;
    private String bodyHtml;
    private String bodyText;

    private GitHubPullRequestReviewCommentBuilder() {}

    public static GitHubPullRequestReviewCommentBuilder builder() {
        return new GitHubPullRequestReviewCommentBuilder();
    }

    public static GitHubPullRequestReviewCommentBuilder builder(final GitHubPullRequestReviewComment from) {
        return new GitHubPullRequestReviewCommentBuilder()
                .isCopilotCodeReview(from.isCopilotCodeReview())
                .copilotCodeReviewSeverity(from.copilotCodeReviewSeverity())
                .copilotCodeReviewSources(from.copilotCodeReviewSources())
                .url(from.url())
                .pullRequestReviewId(from.pullRequestReviewId())
                .id(from.id())
                .nodeId(from.nodeId())
                .diffHunk(from.diffHunk())
                .path(from.path())
                .position(from.position())
                .originalPosition(from.originalPosition())
                .commitId(from.commitId())
                .originalCommitId(from.originalCommitId())
                .inReplyToId(from.inReplyToId())
                .user(from.user())
                .body(from.body())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .htmlUrl(from.htmlUrl())
                .pullRequestUrl(from.pullRequestUrl())
                .authorAssociation(from.authorAssociation())
                .links(from.links())
                .startLine(from.startLine())
                .originalStartLine(from.originalStartLine())
                .startSide(from.startSide())
                .line(from.line())
                .originalLine(from.originalLine())
                .side(from.side())
                .subjectType(from.subjectType())
                .reactions(from.reactions())
                .bodyHtml(from.bodyHtml())
                .bodyText(from.bodyText());
    }

    public GitHubPullRequestReviewCommentBuilder isCopilotCodeReview(final Boolean isCopilotCodeReview) {
        this.isCopilotCodeReview = isCopilotCodeReview;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder copilotCodeReviewSeverity(final GitHubPullRequestReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity) {
        this.copilotCodeReviewSeverity = copilotCodeReviewSeverity;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder copilotCodeReviewSources(final List<GitHubPullRequestReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources) {
        this.copilotCodeReviewSources = copilotCodeReviewSources;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder originalPosition(final Integer originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder links(final GitHubPullRequestReviewCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder startSide(final GitHubPullRequestReviewCommentSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder originalLine(final Integer originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder side(final GitHubPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder subjectType(final GitHubPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubPullRequestReviewCommentBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubPullRequestReviewComment build() {
        return new GitHubPullRequestReviewComment(isCopilotCodeReview, copilotCodeReviewSeverity, copilotCodeReviewSources, url, pullRequestReviewId, id, nodeId, diffHunk, path, position, originalPosition, commitId, originalCommitId, inReplyToId, user, body, createdAt, updatedAt, htmlUrl, pullRequestUrl, authorAssociation, links, startLine, originalStartLine, startSide, line, originalLine, side, subjectType, reactions, bodyHtml, bodyText);
    }
}
