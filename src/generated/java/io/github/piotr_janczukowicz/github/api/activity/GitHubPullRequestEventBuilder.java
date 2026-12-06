package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubPullRequestEventBuilder {

    private String action;
    private int number;
    private GitHubPullRequestEventPullRequest pullRequest;
    private GitHubSimpleUser assignee;
    private List<GitHubSimpleUser> assignees;
    private GitHubLabel label;
    private List<GitHubLabel> labels;

    private GitHubPullRequestEventBuilder() {}

    public static GitHubPullRequestEventBuilder builder() {
        return new GitHubPullRequestEventBuilder();
    }

    public static GitHubPullRequestEventBuilder builder(final GitHubPullRequestEvent from) {
        return new GitHubPullRequestEventBuilder()
                .action(from.action())
                .number(from.number())
                .pullRequest(from.pullRequest())
                .assignee(from.assignee())
                .assignees(from.assignees())
                .label(from.label())
                .labels(from.labels());
    }

    public GitHubPullRequestEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubPullRequestEventBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPullRequestEventBuilder pullRequest(final GitHubPullRequestEventPullRequest pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubPullRequestEventBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubPullRequestEventBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubPullRequestEventBuilder label(final GitHubLabel label) {
        this.label = label;
        return this;
    }

    public GitHubPullRequestEventBuilder labels(final List<GitHubLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubPullRequestEvent build() {
        return new GitHubPullRequestEvent(action, number, pullRequest, assignee, assignees, label, labels);
    }
}
