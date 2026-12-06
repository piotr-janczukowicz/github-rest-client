package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;

@Generated
public final class GitHubListCommentsForRepoFilterBuilder {

    private GitHubListCommentsForRepoSort sort;
    private GitHubDirection direction;
    private Instant since;

    private GitHubListCommentsForRepoFilterBuilder() {}

    public static GitHubListCommentsForRepoFilterBuilder builder() {
        return new GitHubListCommentsForRepoFilterBuilder();
    }

    public static GitHubListCommentsForRepoFilterBuilder builder(final GitHubListCommentsForRepoFilter from) {
        return new GitHubListCommentsForRepoFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .since(from.since());
    }

    public GitHubListCommentsForRepoFilterBuilder sort(final GitHubListCommentsForRepoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListCommentsForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListCommentsForRepoFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubListCommentsForRepoFilter build() {
        return new GitHubListCommentsForRepoFilter(sort, direction, since);
    }
}
