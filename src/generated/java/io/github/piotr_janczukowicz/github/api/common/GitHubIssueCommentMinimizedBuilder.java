package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueCommentMinimizedBuilder {

    private String reason;

    private GitHubIssueCommentMinimizedBuilder() {}

    public static GitHubIssueCommentMinimizedBuilder builder() {
        return new GitHubIssueCommentMinimizedBuilder();
    }

    public static GitHubIssueCommentMinimizedBuilder builder(final GitHubIssueCommentMinimized from) {
        return new GitHubIssueCommentMinimizedBuilder()
                .reason(from.reason());
    }

    public GitHubIssueCommentMinimizedBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubIssueCommentMinimized build() {
        return new GitHubIssueCommentMinimized(reason);
    }
}
