package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepositoriesForUserFilterBuilder {

    private GitHubUserReposListType type;
    private GitHubReposSort sort;
    private GitHubReposSortDirection direction;

    private GitHubListRepositoriesForUserFilterBuilder() {}

    public static GitHubListRepositoriesForUserFilterBuilder builder() {
        return new GitHubListRepositoriesForUserFilterBuilder();
    }

    public static GitHubListRepositoriesForUserFilterBuilder builder(final GitHubListRepositoriesForUserFilter from) {
        return new GitHubListRepositoriesForUserFilterBuilder()
                .type(from.type())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListRepositoriesForUserFilterBuilder type(final GitHubUserReposListType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepositoriesForUserFilterBuilder sort(final GitHubReposSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepositoriesForUserFilterBuilder direction(final GitHubReposSortDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepositoriesForUserFilter build() {
        return new GitHubListRepositoriesForUserFilter(type, sort, direction);
    }
}
