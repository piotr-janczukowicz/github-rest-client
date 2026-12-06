package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubSelectedRepositoriesBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubSelectedRepositoriesBuilder() {}

    public static GitHubSelectedRepositoriesBuilder builder() {
        return new GitHubSelectedRepositoriesBuilder();
    }

    public static GitHubSelectedRepositoriesBuilder builder(final GitHubSelectedRepositories from) {
        return new GitHubSelectedRepositoriesBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubSelectedRepositoriesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubSelectedRepositoriesBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubSelectedRepositories build() {
        return new GitHubSelectedRepositories(totalCount, repositories);
    }
}
