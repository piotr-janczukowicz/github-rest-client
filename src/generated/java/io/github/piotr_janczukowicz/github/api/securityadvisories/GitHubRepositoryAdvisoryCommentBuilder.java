package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubRepositoryAdvisoryCommentBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String htmlUrl;
    private String body;
    private GitHubSimpleUser user;
    private Instant createdAt;
    private Instant updatedAt;
    private String advisoryUrl;
    private GitHubAuthorAssociation authorAssociation;

    private GitHubRepositoryAdvisoryCommentBuilder() {}

    public static GitHubRepositoryAdvisoryCommentBuilder builder() {
        return new GitHubRepositoryAdvisoryCommentBuilder();
    }

    public static GitHubRepositoryAdvisoryCommentBuilder builder(final GitHubRepositoryAdvisoryComment from) {
        return new GitHubRepositoryAdvisoryCommentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .body(from.body())
                .user(from.user())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .advisoryUrl(from.advisoryUrl())
                .authorAssociation(from.authorAssociation());
    }

    public GitHubRepositoryAdvisoryCommentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder advisoryUrl(final String advisoryUrl) {
        this.advisoryUrl = advisoryUrl;
        return this;
    }

    public GitHubRepositoryAdvisoryCommentBuilder authorAssociation(final GitHubAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubRepositoryAdvisoryComment build() {
        return new GitHubRepositoryAdvisoryComment(id, nodeId, url, htmlUrl, body, user, createdAt, updatedAt, advisoryUrl, authorAssociation);
    }
}
