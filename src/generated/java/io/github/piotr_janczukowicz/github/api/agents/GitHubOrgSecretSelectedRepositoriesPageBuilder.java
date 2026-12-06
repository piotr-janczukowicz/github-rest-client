package io.github.piotr_janczukowicz.github.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubOrgSecretSelectedRepositoriesPageBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubOrgSecretSelectedRepositoriesPageBuilder() {}

    public static GitHubOrgSecretSelectedRepositoriesPageBuilder builder() {
        return new GitHubOrgSecretSelectedRepositoriesPageBuilder();
    }

    public static GitHubOrgSecretSelectedRepositoriesPageBuilder builder(final GitHubOrgSecretSelectedRepositoriesPage from) {
        return new GitHubOrgSecretSelectedRepositoriesPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubOrgSecretSelectedRepositoriesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubOrgSecretSelectedRepositoriesPageBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubOrgSecretSelectedRepositoriesPage build() {
        return new GitHubOrgSecretSelectedRepositoriesPage(totalCount, repositories);
    }
}
