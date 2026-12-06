package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCommitCommentBuilder {

    private String htmlUrl;
    private String url;
    private long id;
    private String nodeId;
    private String body;
    private String path;
    private Integer position;
    private Integer line;
    private String commitId;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubAuthorAssociation authorAssociation;
    private GitHubReactionRollup reactions;

    private GitHubCommitCommentBuilder() {}

    public static GitHubCommitCommentBuilder builder() {
        return new GitHubCommitCommentBuilder();
    }

    public static GitHubCommitCommentBuilder builder(final GitHubCommitComment from) {
        return new GitHubCommitCommentBuilder()
                .htmlUrl(from.htmlUrl())
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .body(from.body())
                .path(from.path())
                .position(from.position())
                .line(from.line())
                .commitId(from.commitId())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .authorAssociation(from.authorAssociation())
                .reactions(from.reactions());
    }

    public GitHubCommitCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCommitCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCommitCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCommitCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCommitCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubCommitCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubCommitCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubCommitCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubCommitCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCommitCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCommitCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubCommitCommentBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubCommitComment build() {
        return new GitHubCommitComment(htmlUrl, url, id, nodeId, body, path, position, line, commitId, user, createdAt, updatedAt, authorAssociation, reactions);
    }
}
