package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubIssuesEventBuilder {

    private String action;
    private GitHubIssue issue;
    private GitHubSimpleUser assignee;
    private List<GitHubSimpleUser> assignees;
    private GitHubLabel label;
    private List<GitHubLabel> labels;

    private GitHubIssuesEventBuilder() {}

    public static GitHubIssuesEventBuilder builder() {
        return new GitHubIssuesEventBuilder();
    }

    public static GitHubIssuesEventBuilder builder(final GitHubIssuesEvent from) {
        return new GitHubIssuesEventBuilder()
                .action(from.action())
                .issue(from.issue())
                .assignee(from.assignee())
                .assignees(from.assignees())
                .label(from.label())
                .labels(from.labels());
    }

    public GitHubIssuesEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitHubIssuesEventBuilder issue(final GitHubIssue issue) {
        this.issue = issue;
        return this;
    }

    public GitHubIssuesEventBuilder assignee(final GitHubSimpleUser assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubIssuesEventBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubIssuesEventBuilder label(final GitHubLabel label) {
        this.label = label;
        return this;
    }

    public GitHubIssuesEventBuilder labels(final List<GitHubLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubIssuesEvent build() {
        return new GitHubIssuesEvent(action, issue, assignee, assignees, label, labels);
    }
}
