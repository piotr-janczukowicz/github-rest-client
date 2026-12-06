package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubListTasksForRepoFilterBuilder {

    private GitHubListTasksForRepoSort sort;
    private GitHubListTasksForRepoDirection direction;
    private String state;
    private Boolean isArchived;
    private Instant since;
    private List<Long> creatorId;

    private GitHubListTasksForRepoFilterBuilder() {}

    public static GitHubListTasksForRepoFilterBuilder builder() {
        return new GitHubListTasksForRepoFilterBuilder();
    }

    public static GitHubListTasksForRepoFilterBuilder builder(final GitHubListTasksForRepoFilter from) {
        return new GitHubListTasksForRepoFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .state(from.state())
                .isArchived(from.isArchived())
                .since(from.since())
                .creatorId(from.creatorId());
    }

    public GitHubListTasksForRepoFilterBuilder sort(final GitHubListTasksForRepoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListTasksForRepoFilterBuilder direction(final GitHubListTasksForRepoDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListTasksForRepoFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListTasksForRepoFilterBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubListTasksForRepoFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListTasksForRepoFilterBuilder creatorId(final List<Long> creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitHubListTasksForRepoFilter build() {
        return new GitHubListTasksForRepoFilter(sort, direction, state, isArchived, since, creatorId);
    }
}
