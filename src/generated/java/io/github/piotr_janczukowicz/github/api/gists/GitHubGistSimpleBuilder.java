package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitHubGistSimpleBuilder {

    private GitHubGistSimpleForkOf forkOf;
    private String url;
    private String forksUrl;
    private String commitsUrl;
    private String id;
    private String nodeId;
    private String gitPullUrl;
    private String gitPushUrl;
    private String htmlUrl;
    private Map<String, @Nullable GitHubGistSimpleFile> files;
    private Boolean isPublic;
    private Instant createdAt;
    private Instant updatedAt;
    private String description;
    private Integer comments;
    private Boolean commentsEnabled;
    private String user;
    private String commentsUrl;
    private GitHubSimpleUser owner;
    private Boolean truncated;

    private GitHubGistSimpleBuilder() {}

    public static GitHubGistSimpleBuilder builder() {
        return new GitHubGistSimpleBuilder();
    }

    public static GitHubGistSimpleBuilder builder(final GitHubGistSimple from) {
        return new GitHubGistSimpleBuilder()
                .forkOf(from.forkOf())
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

    public GitHubGistSimpleBuilder forkOf(final GitHubGistSimpleForkOf forkOf) {
        this.forkOf = forkOf;
        return this;
    }

    public GitHubGistSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGistSimpleBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubGistSimpleBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubGistSimpleBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGistSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGistSimpleBuilder gitPullUrl(final String gitPullUrl) {
        this.gitPullUrl = gitPullUrl;
        return this;
    }

    public GitHubGistSimpleBuilder gitPushUrl(final String gitPushUrl) {
        this.gitPushUrl = gitPushUrl;
        return this;
    }

    public GitHubGistSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGistSimpleBuilder files(final Map<String, @Nullable GitHubGistSimpleFile> files) {
        this.files = files;
        return this;
    }

    public GitHubGistSimpleBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubGistSimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGistSimpleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGistSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubGistSimpleBuilder comments(final Integer comments) {
        this.comments = comments;
        return this;
    }

    public GitHubGistSimpleBuilder commentsEnabled(final Boolean commentsEnabled) {
        this.commentsEnabled = commentsEnabled;
        return this;
    }

    public GitHubGistSimpleBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGistSimpleBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubGistSimpleBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubGistSimpleBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitHubGistSimple build() {
        return new GitHubGistSimple(forkOf, url, forksUrl, commitsUrl, id, nodeId, gitPullUrl, gitPushUrl, htmlUrl, files, isPublic, createdAt, updatedAt, description, comments, commentsEnabled, user, commentsUrl, owner, truncated);
    }
}
