package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubListTasksFilterBuilder {

    private GitHubListTasksSort sort;
    private GitHubListTasksDirection direction;
    private String state;
    private Boolean isArchived;
    private Instant since;

    private GitHubListTasksFilterBuilder() {}

    public static GitHubListTasksFilterBuilder builder() {
        return new GitHubListTasksFilterBuilder();
    }

    public static GitHubListTasksFilterBuilder builder(final GitHubListTasksFilter from) {
        return new GitHubListTasksFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .state(from.state())
                .isArchived(from.isArchived())
                .since(from.since());
    }

    public GitHubListTasksFilterBuilder sort(final GitHubListTasksSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListTasksFilterBuilder direction(final GitHubListTasksDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListTasksFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListTasksFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubListTasksFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListTasksFilter build() {
        return new GitHubListTasksFilter(sort, direction, state, isArchived, since);
    }
}
