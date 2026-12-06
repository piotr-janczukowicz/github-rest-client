package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubGistCommentBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String body;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubAuthorAssociation authorAssociation;

    private GitHubGistCommentBuilder() {}

    public static GitHubGistCommentBuilder builder() {
        return new GitHubGistCommentBuilder();
    }

    public static GitHubGistCommentBuilder builder(final GitHubGistComment from) {
        return new GitHubGistCommentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .body(from.body())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .authorAssociation(from.authorAssociation());
    }

    public GitHubGistCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGistCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGistCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGistCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubGistCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubGistCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGistCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGistCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubGistComment build() {
        return new GitHubGistComment(id, nodeId, url, body, user, createdAt, updatedAt, authorAssociation);
    }
}
