package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListIssuesForOrgFilterBuilder {

    private GitHubListIssuesFilterKind filter;
    private GitHubListIssuesState state;
    private String labels;
    private String type;
    private GitHubListIssuesSort sort;
    private GitHubDirection direction;
    private Instant since;

    private GitHubListIssuesForOrgFilterBuilder() {}

    public static GitHubListIssuesForOrgFilterBuilder builder() {
        return new GitHubListIssuesForOrgFilterBuilder();
    }

    public static GitHubListIssuesForOrgFilterBuilder builder(final GitHubListIssuesForOrgFilter from) {
        return new GitHubListIssuesForOrgFilterBuilder()
                .filter(from.filter())
                .state(from.state())
                .labels(from.labels())
                .type(from.type())
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListIssuesForOrgFilterBuilder filter(final GitHubListIssuesFilterKind filter) {
        this.filter = filter;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder state(final GitHubListIssuesState state) {
        this.state = state;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder sort(final GitHubListIssuesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListIssuesForOrgFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListIssuesForOrgFilter build() {
        return new GitHubListIssuesForOrgFilter(filter, state, labels, type, sort, direction, since);
    }
}
