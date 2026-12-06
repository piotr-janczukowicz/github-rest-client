package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubImmutableReleasesSelectedRepositoriesPageBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubImmutableReleasesSelectedRepositoriesPageBuilder() {}

    public static GitHubImmutableReleasesSelectedRepositoriesPageBuilder builder() {
        return new GitHubImmutableReleasesSelectedRepositoriesPageBuilder();
    }

    public static GitHubImmutableReleasesSelectedRepositoriesPageBuilder builder(final GitHubImmutableReleasesSelectedRepositoriesPage from) {
        return new GitHubImmutableReleasesSelectedRepositoriesPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubImmutableReleasesSelectedRepositoriesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubImmutableReleasesSelectedRepositoriesPageBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubImmutableReleasesSelectedRepositoriesPage build() {
        return new GitHubImmutableReleasesSelectedRepositoriesPage(totalCount, repositories);
    }
}
