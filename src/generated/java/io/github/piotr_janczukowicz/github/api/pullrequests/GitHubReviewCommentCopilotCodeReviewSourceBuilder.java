package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewCommentCopilotCodeReviewSourceBuilder {

    private GitHubReviewCommentCopilotCodeReviewSourceKind kind;
    private String name;
    private String path;
    private String contributorId;
    private GitHubReviewCommentCopilotCodeReviewSourceScope scope;
    private String pluginName;

    private GitHubReviewCommentCopilotCodeReviewSourceBuilder() {}

    public static GitHubReviewCommentCopilotCodeReviewSourceBuilder builder() {
        return new GitHubReviewCommentCopilotCodeReviewSourceBuilder();
    }

    public static GitHubReviewCommentCopilotCodeReviewSourceBuilder builder(final GitHubReviewCommentCopilotCodeReviewSource from) {
        return new GitHubReviewCommentCopilotCodeReviewSourceBuilder()
                .kind(from.kind())
                .name(from.name())
                .path(from.path())
                .contributorId(from.contributorId())
                .scope(from.scope())
                .pluginName(from.pluginName());
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder kind(final GitHubReviewCommentCopilotCodeReviewSourceKind kind) {
        this.kind = kind;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder contributorId(final String contributorId) {
        this.contributorId = contributorId;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder scope(final GitHubReviewCommentCopilotCodeReviewSourceScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSourceBuilder pluginName(final String pluginName) {
        this.pluginName = pluginName;
        return this;
    }

    public GitHubReviewCommentCopilotCodeReviewSource build() {
        return new GitHubReviewCommentCopilotCodeReviewSource(kind, name, path, contributorId, scope, pluginName);
    }
}
