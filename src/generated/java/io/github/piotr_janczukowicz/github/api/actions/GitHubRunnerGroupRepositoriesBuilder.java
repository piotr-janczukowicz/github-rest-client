package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubRunnerGroupRepositoriesBuilder {

    private int totalCount;
    private List<GitHubMinimalRepository> repositories;

    private GitHubRunnerGroupRepositoriesBuilder() {}

    public static GitHubRunnerGroupRepositoriesBuilder builder() {
        return new GitHubRunnerGroupRepositoriesBuilder();
    }

    public static GitHubRunnerGroupRepositoriesBuilder builder(final GitHubRunnerGroupRepositories from) {
        return new GitHubRunnerGroupRepositoriesBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubRunnerGroupRepositoriesBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnerGroupRepositoriesBuilder repositories(final List<GitHubMinimalRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubRunnerGroupRepositories build() {
        return new GitHubRunnerGroupRepositories(totalCount, repositories);
    }
}
