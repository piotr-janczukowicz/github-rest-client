package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListForksFilterBuilder {

    private GitHubRepoForksSort sort;

    private GitHubListForksFilterBuilder() {}

    public static GitHubListForksFilterBuilder builder() {
        return new GitHubListForksFilterBuilder();
    }

    public static GitHubListForksFilterBuilder builder(final GitHubListForksFilter from) {
        return new GitHubListForksFilterBuilder()
                .sort(from.sort());
    }

    public GitHubListForksFilterBuilder sort(final GitHubRepoForksSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListForksFilter build() {
        return new GitHubListForksFilter(sort);
    }
}
