package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListIssuesForAuthenticatedUserFilterBuilder {

    private GitHubListIssuesFilterKind filter;
    private GitHubListIssuesState state;
    private String labels;
    private GitHubListIssuesSort sort;
    private GitHubDirection direction;
    private Instant since;

    private GitHubListIssuesForAuthenticatedUserFilterBuilder() {}

    public static GitHubListIssuesForAuthenticatedUserFilterBuilder builder() {
        return new GitHubListIssuesForAuthenticatedUserFilterBuilder();
    }

    public static GitHubListIssuesForAuthenticatedUserFilterBuilder builder(final GitHubListIssuesForAuthenticatedUserFilter from) {
        return new GitHubListIssuesForAuthenticatedUserFilterBuilder()
                .filter(from.filter())
                .state(from.state())
                .labels(from.labels())
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder filter(final GitHubListIssuesFilterKind filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder state(final GitHubListIssuesState state) {
        this.state = state;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder sort(final GitHubListIssuesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListIssuesForAuthenticatedUserFilter build() {
        return new GitHubListIssuesForAuthenticatedUserFilter(filter, state, labels, sort, direction, since);
    }
}
