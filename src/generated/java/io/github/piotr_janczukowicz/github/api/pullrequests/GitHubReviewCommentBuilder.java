package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentLinks;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSide;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewCommentSubjectType;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubReviewCommentBuilder {

    private Boolean isCopilotCodeReview;
    private GitHubReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity;
    private List<GitHubReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources;
    private String url;
    private Long pullRequestReviewId;
    private long id;
    private String nodeId;
    private String diffHunk;
    private String path;
    private Integer position;
    private int originalPosition;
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
    private String bodyText;
    private String bodyHtml;
    private GitHubReactionRollup reactions;
    private GitHubPullRequestReviewCommentSide side;
    private GitHubPullRequestReviewCommentSide startSide;
    private Integer line;
    private Integer originalLine;
    private Integer startLine;
    private Integer originalStartLine;
    private GitHubPullRequestReviewCommentSubjectType subjectType;

    private GitHubReviewCommentBuilder() {}

    public static GitHubReviewCommentBuilder builder() {
        return new GitHubReviewCommentBuilder();
    }

    public static GitHubReviewCommentBuilder builder(final GitHubReviewComment from) {
        return new GitHubReviewCommentBuilder()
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
                .bodyText(from.bodyText())
                .bodyHtml(from.bodyHtml())
                .reactions(from.reactions())
                .side(from.side())
                .startSide(from.startSide())
                .line(from.line())
                .originalLine(from.originalLine())
                .startLine(from.startLine())
                .originalStartLine(from.originalStartLine())
                .subjectType(from.subjectType());
    }

    public GitHubReviewCommentBuilder isCopilotCodeReview(final Boolean isCopilotCodeReview) {
        this.isCopilotCodeReview = isCopilotCodeReview;
        return this;
    }

    public GitHubReviewCommentBuilder copilotCodeReviewSeverity(final GitHubReviewCommentCopilotCodeReviewSeverity copilotCodeReviewSeverity) {
        this.copilotCodeReviewSeverity = copilotCodeReviewSeverity;
        return this;
    }

    public GitHubReviewCommentBuilder copilotCodeReviewSources(final List<GitHubReviewCommentCopilotCodeReviewSource> copilotCodeReviewSources) {
        this.copilotCodeReviewSources = copilotCodeReviewSources;
        return this;
    }

    public GitHubReviewCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubReviewCommentBuilder pullRequestReviewId(final Long pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubReviewCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubReviewCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubReviewCommentBuilder diffHunk(final String diffHunk) {
        this.diffHunk = diffHunk;
        return this;
    }

    public GitHubReviewCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubReviewCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubReviewCommentBuilder originalPosition(final int originalPosition) {
        this.originalPosition = originalPosition;
        return this;
    }

    public GitHubReviewCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubReviewCommentBuilder originalCommitId(final String originalCommitId) {
        this.originalCommitId = originalCommitId;
        return this;
    }

    public GitHubReviewCommentBuilder inReplyToId(final Long inReplyToId) {
        this.inReplyToId = inReplyToId;
        return this;
    }

    public GitHubReviewCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubReviewCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubReviewCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubReviewCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubReviewCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubReviewCommentBuilder pullRequestUrl(final String pullRequestUrl) {
        this.pullRequestUrl = pullRequestUrl;
        return this;
    }

    public GitHubReviewCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubReviewCommentBuilder links(final GitHubPullRequestReviewCommentLinks links) {
        this.links = links;
        return this;
    }

    public GitHubReviewCommentBuilder bodyText(final String bodyText) {
        this.bodyText = bodyText;
        return this;
    }

    public GitHubReviewCommentBuilder bodyHtml(final String bodyHtml) {
        this.bodyHtml = bodyHtml;
        return this;
    }

    public GitHubReviewCommentBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubReviewCommentBuilder side(final GitHubPullRequestReviewCommentSide side) {
        this.side = side;
        return this;
    }

    public GitHubReviewCommentBuilder startSide(final GitHubPullRequestReviewCommentSide startSide) {
        this.startSide = startSide;
        return this;
    }

    public GitHubReviewCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubReviewCommentBuilder originalLine(final Integer originalLine) {
        this.originalLine = originalLine;
        return this;
    }

    public GitHubReviewCommentBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubReviewCommentBuilder originalStartLine(final Integer originalStartLine) {
        this.originalStartLine = originalStartLine;
        return this;
    }

    public GitHubReviewCommentBuilder subjectType(final GitHubPullRequestReviewCommentSubjectType subjectType) {
        this.subjectType = subjectType;
        return this;
    }

    public GitHubReviewComment build() {
        return new GitHubReviewComment(isCopilotCodeReview, copilotCodeReviewSeverity, copilotCodeReviewSources, url, pullRequestReviewId, id, nodeId, diffHunk, path, position, originalPosition, commitId, originalCommitId, inReplyToId, user, body, createdAt, updatedAt, htmlUrl, pullRequestUrl, authorAssociation, links, bodyText, bodyHtml, reactions, side, startSide, line, originalLine, startLine, originalStartLine, subjectType);
    }
}
