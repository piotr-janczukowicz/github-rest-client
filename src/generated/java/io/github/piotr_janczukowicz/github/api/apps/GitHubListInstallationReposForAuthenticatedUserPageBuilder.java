package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListInstallationReposForAuthenticatedUserPageBuilder {

    private int totalCount;
    private String repositorySelection;
    private List<GitHubListInstallationReposForAuthenticatedUserRepository> repositories;

    private GitHubListInstallationReposForAuthenticatedUserPageBuilder() {}

    public static GitHubListInstallationReposForAuthenticatedUserPageBuilder builder() {
        return new GitHubListInstallationReposForAuthenticatedUserPageBuilder();
    }

    public static GitHubListInstallationReposForAuthenticatedUserPageBuilder builder(final GitHubListInstallationReposForAuthenticatedUserPage from) {
        return new GitHubListInstallationReposForAuthenticatedUserPageBuilder()
                .totalCount(from.totalCount())
                .repositorySelection(from.repositorySelection())
                .repositories(from.repositories());
    }

    public GitHubListInstallationReposForAuthenticatedUserPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubListInstallationReposForAuthenticatedUserPageBuilder repositorySelection(final String repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubListInstallationReposForAuthenticatedUserPageBuilder repositories(final List<GitHubListInstallationReposForAuthenticatedUserRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubListInstallationReposForAuthenticatedUserPage build() {
        return new GitHubListInstallationReposForAuthenticatedUserPage(totalCount, repositorySelection, repositories);
    }
}
