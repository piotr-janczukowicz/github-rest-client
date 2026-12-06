package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListReposAccessibleToInstallationPageBuilder {

    private int totalCount;
    private List<GitHubListReposAccessibleToInstallationRepository> repositories;
    private String repositorySelection;

    private GitHubListReposAccessibleToInstallationPageBuilder() {}

    public static GitHubListReposAccessibleToInstallationPageBuilder builder() {
        return new GitHubListReposAccessibleToInstallationPageBuilder();
    }

    public static GitHubListReposAccessibleToInstallationPageBuilder builder(final GitHubListReposAccessibleToInstallationPage from) {
        return new GitHubListReposAccessibleToInstallationPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories())
                .repositorySelection(from.repositorySelection());
    }

    public GitHubListReposAccessibleToInstallationPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListReposAccessibleToInstallationPageBuilder repositories(final List<GitHubListReposAccessibleToInstallationRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubListReposAccessibleToInstallationPageBuilder repositorySelection(final String repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubListReposAccessibleToInstallationPage build() {
        return new GitHubListReposAccessibleToInstallationPage(totalCount, repositories, repositorySelection);
    }
}
