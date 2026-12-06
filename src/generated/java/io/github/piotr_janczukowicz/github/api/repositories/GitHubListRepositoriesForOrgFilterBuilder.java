package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListRepositoriesForOrgFilterBuilder {

    private GitHubOrgReposListType type;
    private GitHubReposSort sort;
    private GitHubReposSortDirection direction;

    private GitHubListRepositoriesForOrgFilterBuilder() {}

    public static GitHubListRepositoriesForOrgFilterBuilder builder() {
        return new GitHubListRepositoriesForOrgFilterBuilder();
    }

    public static GitHubListRepositoriesForOrgFilterBuilder builder(final GitHubListRepositoriesForOrgFilter from) {
        return new GitHubListRepositoriesForOrgFilterBuilder()
                .type(from.type())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListRepositoriesForOrgFilterBuilder type(final GitHubOrgReposListType type) {
        this.type = type;
        return this;
    }

    public GitHubListRepositoriesForOrgFilterBuilder sort(final GitHubReposSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListRepositoriesForOrgFilterBuilder direction(final GitHubReposSortDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListRepositoriesForOrgFilter build() {
        return new GitHubListRepositoriesForOrgFilter(type, sort, direction);
    }
}
