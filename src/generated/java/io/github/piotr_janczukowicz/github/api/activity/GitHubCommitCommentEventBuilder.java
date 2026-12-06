package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitCommentEventBuilder {

    private String action;
    private GitHubCommitCommentEventComment comment;

    private GitHubCommitCommentEventBuilder() {}

    public static GitHubCommitCommentEventBuilder builder() {
        return new GitHubCommitCommentEventBuilder();
    }

    public static GitHubCommitCommentEventBuilder builder(final GitHubCommitCommentEvent from) {
        return new GitHubCommitCommentEventBuilder()
                .action(from.action())
                .comment(from.comment());
    }

    public GitHubCommitCommentEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubCommitCommentEventBuilder comment(final GitHubCommitCommentEventComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubCommitCommentEvent build() {
        return new GitHubCommitCommentEvent(action, comment);
    }
}
