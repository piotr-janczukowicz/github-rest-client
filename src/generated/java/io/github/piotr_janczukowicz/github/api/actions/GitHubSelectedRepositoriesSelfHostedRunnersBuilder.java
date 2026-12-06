package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.util.List;

@Generated
public final class GitHubSelectedRepositoriesSelfHostedRunnersBuilder {

    private Integer totalCount;
    private List<GitHubRepository> repositories;

    private GitHubSelectedRepositoriesSelfHostedRunnersBuilder() {}

    public static GitHubSelectedRepositoriesSelfHostedRunnersBuilder builder() {
        return new GitHubSelectedRepositoriesSelfHostedRunnersBuilder();
    }

    public static GitHubSelectedRepositoriesSelfHostedRunnersBuilder builder(final GitHubSelectedRepositoriesSelfHostedRunners from) {
        return new GitHubSelectedRepositoriesSelfHostedRunnersBuilder()
                .totalCount(from.totalCount())
                .repositories(from.repositories());
    }

    public GitHubSelectedRepositoriesSelfHostedRunnersBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubSelectedRepositoriesSelfHostedRunnersBuilder repositories(final List<GitHubRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubSelectedRepositoriesSelfHostedRunners build() {
        return new GitHubSelectedRepositoriesSelfHostedRunners(totalCount, repositories);
    }
}
