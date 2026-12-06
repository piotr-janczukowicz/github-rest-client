package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListIssuesForRepoFilterBuilder {

    private String milestone;
    private GitHubListIssuesState state;
    private String assignee;
    private String type;
    private String creator;
    private String mentioned;
    private String issueFieldValues;
    private String labels;
    private GitHubListIssuesSort sort;
    private GitHubDirection direction;
    private Instant since;

    private GitHubListIssuesForRepoFilterBuilder() {}

    public static GitHubListIssuesForRepoFilterBuilder builder() {
        return new GitHubListIssuesForRepoFilterBuilder();
    }

    public static GitHubListIssuesForRepoFilterBuilder builder(final GitHubListIssuesForRepoFilter from) {
        return new GitHubListIssuesForRepoFilterBuilder()
                .milestone(from.milestone())
                .state(from.state())
                .assignee(from.assignee())
                .type(from.type())
                .creator(from.creator())
                .mentioned(from.mentioned())
                .issueFieldValues(from.issueFieldValues())
                .labels(from.labels())
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListIssuesForRepoFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder state(final GitHubListIssuesState state) {
        this.state = state;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder creator(final String creator) {
        this.creator = creator;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder mentioned(final String mentioned) {
        this.mentioned = mentioned;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder issueFieldValues(final String issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder sort(final GitHubListIssuesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListIssuesForRepoFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListIssuesForRepoFilter build() {
        return new GitHubListIssuesForRepoFilter(milestone, state, assignee, type, creator, mentioned, issueFieldValues, labels, sort, direction, since);
    }
}
