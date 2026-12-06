package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubCommitCommentEventCommentBuilder {

    private String htmlUrl;
    private String url;
    private Long id;
    private String nodeId;
    private String body;
    private String path;
    private Integer position;
    private Integer line;
    private String commitId;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubReactionRollup reactions;
    private GitHubAuthorAssociation authorAssociation;

    private GitHubCommitCommentEventCommentBuilder() {}

    public static GitHubCommitCommentEventCommentBuilder builder() {
        return new GitHubCommitCommentEventCommentBuilder();
    }

    public static GitHubCommitCommentEventCommentBuilder builder(final GitHubCommitCommentEventComment from) {
        return new GitHubCommitCommentEventCommentBuilder()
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
                .reactions(from.reactions())
                .authorAssociation(from.authorAssociation());
    }

    public GitHubCommitCommentEventCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder line(final Integer line) {
        this.line = line;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder reactions(final GitHubReactionRollup reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubCommitCommentEventCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubCommitCommentEventComment build() {
        return new GitHubCommitCommentEventComment(htmlUrl, url, id, nodeId, body, path, position, line, commitId, user, createdAt, updatedAt, reactions, authorAssociation);
    }
}
