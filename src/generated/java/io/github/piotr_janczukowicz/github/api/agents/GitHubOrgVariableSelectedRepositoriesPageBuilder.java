package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubOrgVariableSelectedRepositoriesPageBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubOrgVariableSelectedRepositoriesPageBuilder() {}

    public static GitHubOrgVariableSelectedRepositoriesPageBuilder builder() {
        return new GitHubOrgVariableSelectedRepositoriesPageBuilder();
    }

    public static GitHubOrgVariableSelectedRepositoriesPageBuilder builder(final GitHubOrgVariableSelectedRepositoriesPage from) {
        return new GitHubOrgVariableSelectedRepositoriesPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubOrgVariableSelectedRepositoriesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgVariableSelectedRepositoriesPageBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubOrgVariableSelectedRepositoriesPage build() {
        return new GitHubOrgVariableSelectedRepositoriesPage(totalCount, repositories);
    }
}
