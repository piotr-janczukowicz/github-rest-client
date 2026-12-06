package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListReposStarredByAuthenticatedUserFilterBuilder {

    private GitHubSortStarred sort;
    private GitHubDirection direction;

    private GitHubListReposStarredByAuthenticatedUserFilterBuilder() {}

    public static GitHubListReposStarredByAuthenticatedUserFilterBuilder builder() {
        return new GitHubListReposStarredByAuthenticatedUserFilterBuilder();
    }

    public static GitHubListReposStarredByAuthenticatedUserFilterBuilder builder(final GitHubListReposStarredByAuthenticatedUserFilter from) {
        return new GitHubListReposStarredByAuthenticatedUserFilterBuilder()
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListReposStarredByAuthenticatedUserFilterBuilder sort(final GitHubSortStarred sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListReposStarredByAuthenticatedUserFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListReposStarredByAuthenticatedUserFilter build() {
        return new GitHubListReposStarredByAuthenticatedUserFilter(sort, direction);
    }
}
