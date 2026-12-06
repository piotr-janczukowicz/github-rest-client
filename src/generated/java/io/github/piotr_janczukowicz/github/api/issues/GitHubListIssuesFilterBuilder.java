package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListIssuesFilterBuilder {

    private GitHubListIssuesFilterKind filter;
    private GitHubListIssuesState state;
    private String labels;
    private GitHubListIssuesSort sort;
    private GitHubDirection direction;
    private Instant since;
    private Boolean collab;
    private Boolean orgs;
    private Boolean owned;
    private Boolean pulls;

    private GitHubListIssuesFilterBuilder() {}

    public static GitHubListIssuesFilterBuilder builder() {
        return new GitHubListIssuesFilterBuilder();
    }

    public static GitHubListIssuesFilterBuilder builder(final GitHubListIssuesFilter from) {
        return new GitHubListIssuesFilterBuilder()
                .filter(from.filter())
                .state(from.state())
                .labels(from.labels())
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since())
                .collab(from.collab())
                .orgs(from.orgs())
                .owned(from.owned())
                .pulls(from.pulls());
    }

    public GitHubListIssuesFilterBuilder filter(final GitHubListIssuesFilterKind filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListIssuesFilterBuilder state(final GitHubListIssuesState state) {
        this.state = state;
        return this;
    }

    public GitHubListIssuesFilterBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitHubListIssuesFilterBuilder sort(final GitHubListIssuesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListIssuesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListIssuesFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListIssuesFilterBuilder collab(final Boolean collab) {
        this.collab = collab;
        return this;
    }

    public GitHubListIssuesFilterBuilder orgs(final Boolean orgs) {
        this.orgs = orgs;
        return this;
    }

    public GitHubListIssuesFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitHubListIssuesFilterBuilder pulls(final Boolean pulls) {
        this.pulls = pulls;
        return this;
    }

    public GitHubListIssuesFilter build() {
        return new GitHubListIssuesFilter(filter, state, labels, sort, direction, since, collab, orgs, owned, pulls);
    }
}
