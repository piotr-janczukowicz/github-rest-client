package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder {

    private GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind kind;
    private String name;
    private String path;
    private String contributorId;
    private GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope scope;
    private String pluginName;

    private GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder() {}

    public static GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder builder() {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder();
    }

    public static GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder builder(final GitHubPullRequestReviewCommentCopilotCodeReviewSource from) {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder()
                .kind(from.kind())
                .name(from.name())
                .path(from.path())
                .contributorId(from.contributorId())
                .scope(from.scope())
                .pluginName(from.pluginName());
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder kind(final GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind kind) {
        this.kind = kind;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder contributorId(final String contributorId) {
        this.contributorId = contributorId;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder scope(final GitHubPullRequestReviewCommentCopilotCodeReviewSourceScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder pluginName(final String pluginName) {
        this.pluginName = pluginName;
        return this;
    }

    public GitHubPullRequestReviewCommentCopilotCodeReviewSource build() {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSource(kind, name, path, contributorId, scope, pluginName);
    }
}
