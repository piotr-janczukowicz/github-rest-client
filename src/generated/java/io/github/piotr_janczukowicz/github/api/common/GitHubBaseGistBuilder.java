package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubBaseGistBuilder {

    private String url;
    private String forksUrl;
    private String commitsUrl;
    private String id;
    private String nodeId;
    private String gitPullUrl;
    private String gitPushUrl;
    private String htmlUrl;
    private Map<String, GitHubBaseGistFile> files;
    private boolean isPublic;
    private Instant createdAt;
    private Instant updatedAt;
    private String description;
    private int comments;
    private Boolean commentsEnabled;
    private String commentsUrl;
    private GitHubSimpleUser owner;
    private Boolean truncated;

    private GitHubBaseGistBuilder() {}

    public static GitHubBaseGistBuilder builder() {
        return new GitHubBaseGistBuilder();
    }

    public static GitHubBaseGistBuilder builder(final GitHubBaseGist from) {
        return new GitHubBaseGistBuilder()
                .url(from.url())
                .forksUrl(from.forksUrl())
                .commitsUrl(from.commitsUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .gitPullUrl(from.gitPullUrl())
                .gitPushUrl(from.gitPushUrl())
                .htmlUrl(from.htmlUrl())
                .files(from.files())
                .isPublic(from.isPublic())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .description(from.description())
                .comments(from.comments())
                .commentsEnabled(from.commentsEnabled())
                .commentsUrl(from.commentsUrl())
                .owner(from.owner())
                .truncated(from.truncated());
    }

    public GitHubBaseGistBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBaseGistBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubBaseGistBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubBaseGistBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBaseGistBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubBaseGistBuilder gitPullUrl(final String gitPullUrl) {
        this.gitPullUrl = gitPullUrl;
        return this;
    }

    public GitHubBaseGistBuilder gitPushUrl(final String gitPushUrl) {
        this.gitPushUrl = gitPushUrl;
        return this;
    }

    public GitHubBaseGistBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubBaseGistBuilder files(final Map<String, GitHubBaseGistFile> files) {
        this.files = files;
        return this;
    }

    public GitHubBaseGistBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubBaseGistBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubBaseGistBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubBaseGistBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubBaseGistBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubBaseGistBuilder commentsEnabled(final Boolean commentsEnabled) {
        this.commentsEnabled = commentsEnabled;
        return this;
    }

    public GitHubBaseGistBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubBaseGistBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubBaseGistBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubBaseGist build() {
        return new GitHubBaseGist(url, forksUrl, commitsUrl, id, nodeId, gitPullUrl, gitPushUrl, htmlUrl, files, isPublic, createdAt, updatedAt, description, comments, commentsEnabled, commentsUrl, owner, truncated);
    }
}
