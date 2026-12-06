package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.util.List;

@Generated
public final class GitHubSelectedRepositoriesEnabledActionsBuilder {

    private int totalCount;
    private List<GitHubRepository> repositories;

    private GitHubSelectedRepositoriesEnabledActionsBuilder() {}

    public static GitHubSelectedRepositoriesEnabledActionsBuilder builder() {
        return new GitHubSelectedRepositoriesEnabledActionsBuilder();
    }

    public static GitHubSelectedRepositoriesEnabledActionsBuilder builder(final GitHubSelectedRepositoriesEnabledActions from) {
        return new GitHubSelectedRepositoriesEnabledActionsBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubSelectedRepositoriesEnabledActionsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubSelectedRepositoriesEnabledActionsBuilder repositories(final List<GitHubRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubSelectedRepositoriesEnabledActions build() {
        return new GitHubSelectedRepositoriesEnabledActions(totalCount, repositories);
    }
}
