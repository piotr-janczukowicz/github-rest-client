package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;

@Generated
public final class GitHubIssueCommentEventBuilder {

    private String action;
    private GitHubIssue issue;
    private GitHubIssueComment comment;

    private GitHubIssueCommentEventBuilder() {}

    public static GitHubIssueCommentEventBuilder builder() {
        return new GitHubIssueCommentEventBuilder();
    }

    public static GitHubIssueCommentEventBuilder builder(final GitHubIssueCommentEvent from) {
        return new GitHubIssueCommentEventBuilder()
                .action(from.action())
                .issue(from.issue())
                .comment(from.comment());
    }

    public GitHubIssueCommentEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubIssueCommentEventBuilder issue(final GitHubIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubIssueCommentEventBuilder comment(final GitHubIssueComment comment) {
        this.comment = comment;
        return this;
    }

    public GitHubIssueCommentEvent build() {
        return new GitHubIssueCommentEvent(action, issue, comment);
    }
}
