package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListPublicRepositoriesFilterBuilder {

    private GitHubPublicReposVisibility visibility;

    private GitHubListPublicRepositoriesFilterBuilder() {}

    public static GitHubListPublicRepositoriesFilterBuilder builder() {
        return new GitHubListPublicRepositoriesFilterBuilder();
    }

    public static GitHubListPublicRepositoriesFilterBuilder builder(final GitHubListPublicRepositoriesFilter from) {
        return new GitHubListPublicRepositoriesFilterBuilder()
                .visibility(from.visibility());
    }

    public GitHubListPublicRepositoriesFilterBuilder visibility(final GitHubPublicReposVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubListPublicRepositoriesFilter build() {
        return new GitHubListPublicRepositoriesFilter(visibility);
    }
}
