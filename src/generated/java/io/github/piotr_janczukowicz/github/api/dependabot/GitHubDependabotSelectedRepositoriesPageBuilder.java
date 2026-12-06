package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubDependabotSelectedRepositoriesPageBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubDependabotSelectedRepositoriesPageBuilder() {}

    public static GitHubDependabotSelectedRepositoriesPageBuilder builder() {
        return new GitHubDependabotSelectedRepositoriesPageBuilder();
    }

    public static GitHubDependabotSelectedRepositoriesPageBuilder builder(final GitHubDependabotSelectedRepositoriesPage from) {
        return new GitHubDependabotSelectedRepositoriesPageBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubDependabotSelectedRepositoriesPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDependabotSelectedRepositoriesPageBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubDependabotSelectedRepositoriesPage build() {
        return new GitHubDependabotSelectedRepositoriesPage(totalCount, repositories);
    }
}
