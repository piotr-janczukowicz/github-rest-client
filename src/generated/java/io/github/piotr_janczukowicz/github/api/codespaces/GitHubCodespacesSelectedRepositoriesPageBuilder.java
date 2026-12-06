package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubCodespacesSelectedRepositoriesPageBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubCodespacesSelectedRepositoriesPageBuilder() {}

    public static GitHubCodespacesSelectedRepositoriesPageBuilder builder() {
        return new GitHubCodespacesSelectedRepositoriesPageBuilder();
    }

    public static GitHubCodespacesSelectedRepositoriesPageBuilder builder(final GitHubCodespacesSelectedRepositoriesPage from) {
        return new GitHubCodespacesSelectedRepositoriesPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubCodespacesSelectedRepositoriesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCodespacesSelectedRepositoriesPageBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubCodespacesSelectedRepositoriesPage build() {
        return new GitHubCodespacesSelectedRepositoriesPage(totalCount, repositories);
    }
}
