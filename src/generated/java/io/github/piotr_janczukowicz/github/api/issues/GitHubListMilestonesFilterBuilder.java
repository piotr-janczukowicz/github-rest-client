package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListMilestonesFilterBuilder {

    private GitHubListIssuesState state;
    private GitHubListMilestonesSort sort;
    private GitHubDirection direction;

    private GitHubListMilestonesFilterBuilder() {}

    public static GitHubListMilestonesFilterBuilder builder() {
        return new GitHubListMilestonesFilterBuilder();
    }

    public static GitHubListMilestonesFilterBuilder builder(final GitHubListMilestonesFilter from) {
        return new GitHubListMilestonesFilterBuilder()
                .state(from.state())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListMilestonesFilterBuilder state(final GitHubListIssuesState state) {
        this.state = state;
        return this;
    }

    public GitHubListMilestonesFilterBuilder sort(final GitHubListMilestonesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListMilestonesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListMilestonesFilter build() {
        return new GitHubListMilestonesFilter(state, sort, direction);
    }
}
