package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListReposStarredByUserFilterBuilder {

    private GitHubSortStarred sort;
    private GitHubDirection direction;

    private GitHubListReposStarredByUserFilterBuilder() {}

    public static GitHubListReposStarredByUserFilterBuilder builder() {
        return new GitHubListReposStarredByUserFilterBuilder();
    }

    public static GitHubListReposStarredByUserFilterBuilder builder(final GitHubListReposStarredByUserFilter from) {
        return new GitHubListReposStarredByUserFilterBuilder()
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListReposStarredByUserFilterBuilder sort(final GitHubSortStarred sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListReposStarredByUserFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListReposStarredByUserFilter build() {
        return new GitHubListReposStarredByUserFilter(sort, direction);
    }
}
