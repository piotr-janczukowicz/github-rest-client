package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReviewCommentCopilotCodeReviewSourceBuilder {

    private GitHubReviewCommentCopilotCodeReviewSourceKind kind;
    private String name;
    private String path;

    private GitHubReviewCommentCopilotCodeReviewSourceBuilder() {}

    public static GitHubReviewCommentCopilotCodeReviewSourceBuilder builder() {
        return new GitHubReviewCommentCopilotCodeReviewSourceBuilder();
    }

    public static GitHubReviewCommentCopilotCodeReviewSourceBuilder builder(final GitHubReviewCommentCopilotCodeReviewSource from) {
        return new GitHubReviewCommentCopilotCodeReviewSourceBuilder()
                .kind(from.kind())
                .name(from.name())
                .path(from.path());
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

    public GitHubReviewCommentCopilotCodeReviewSource build() {
        return new GitHubReviewCommentCopilotCodeReviewSource(kind, name, path);
    }
}
