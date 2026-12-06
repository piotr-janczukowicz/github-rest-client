package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListPreReceiveHooksForRepoFilterBuilder {

    private GitHubDirection direction;
    private GitHubListPreReceiveHooksForRepoSort sort;

    private GitHubListPreReceiveHooksForRepoFilterBuilder() {}

    public static GitHubListPreReceiveHooksForRepoFilterBuilder builder() {
        return new GitHubListPreReceiveHooksForRepoFilterBuilder();
    }

    public static GitHubListPreReceiveHooksForRepoFilterBuilder builder(final GitHubListPreReceiveHooksForRepoFilter from) {
        return new GitHubListPreReceiveHooksForRepoFilterBuilder()
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListPreReceiveHooksForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPreReceiveHooksForRepoFilterBuilder sort(final GitHubListPreReceiveHooksForRepoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListPreReceiveHooksForRepoFilter build() {
        return new GitHubListPreReceiveHooksForRepoFilter(direction, sort);
    }
}
