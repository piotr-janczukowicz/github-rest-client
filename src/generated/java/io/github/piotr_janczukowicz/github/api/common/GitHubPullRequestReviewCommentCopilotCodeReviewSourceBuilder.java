package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder {

    private GitHubPullRequestReviewCommentCopilotCodeReviewSourceKind kind;
    private String name;
    private String path;

    private GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder() {}

    public static GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder builder() {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder();
    }

    public static GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder builder(final GitHubPullRequestReviewCommentCopilotCodeReviewSource from) {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSourceBuilder()
                .kind(from.kind())
                .name(from.name())
                .path(from.path());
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

    public GitHubPullRequestReviewCommentCopilotCodeReviewSource build() {
        return new GitHubPullRequestReviewCommentCopilotCodeReviewSource(kind, name, path);
    }
}
