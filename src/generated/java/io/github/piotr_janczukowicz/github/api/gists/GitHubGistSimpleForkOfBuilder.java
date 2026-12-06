package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubGistSimpleForkOfBuilder {

    private String url;
    private String forksUrl;
    private String commitsUrl;
    private String id;
    private String nodeId;
    private String gitPullUrl;
    private String gitPushUrl;
    private String htmlUrl;
    private Map<String, GitHubGistSimpleForkOfFile> files;
    private boolean isPublic;
    private Instant createdAt;
    private Instant updatedAt;
    private String description;
    private int comments;
    private Boolean commentsEnabled;
    private GitHubSimpleUser user;
    private String commentsUrl;
    private GitHubSimpleUser owner;
    private Boolean truncated;

    private GitHubGistSimpleForkOfBuilder() {}

    public static GitHubGistSimpleForkOfBuilder builder() {
        return new GitHubGistSimpleForkOfBuilder();
    }

    public static GitHubGistSimpleForkOfBuilder builder(final GitHubGistSimpleForkOf from) {
        return new GitHubGistSimpleForkOfBuilder()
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
                .user(from.user())
                .commentsUrl(from.commentsUrl())
                .owner(from.owner())
                .truncated(from.truncated());
    }

    public GitHubGistSimpleForkOfBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder gitPullUrl(final String gitPullUrl) {
        this.gitPullUrl = gitPullUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder gitPushUrl(final String gitPushUrl) {
        this.gitPushUrl = gitPushUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder files(final Map<String, GitHubGistSimpleForkOfFile> files) {
        this.files = files;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder commentsEnabled(final Boolean commentsEnabled) {
        this.commentsEnabled = commentsEnabled;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGistSimpleForkOfBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubGistSimpleForkOf build() {
        return new GitHubGistSimpleForkOf(url, forksUrl, commitsUrl, id, nodeId, gitPullUrl, gitPushUrl, htmlUrl, files, isPublic, createdAt, updatedAt, description, comments, commentsEnabled, user, commentsUrl, owner, truncated);
    }
}
