package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnersBuilder {

    private int totalCount;
    private List<GitHubRunner> runners;

    private GitHubRunnersBuilder() {}

    public static GitHubRunnersBuilder builder() {
        return new GitHubRunnersBuilder();
    }

    public static GitHubRunnersBuilder builder(final GitHubRunners from) {
        return new GitHubRunnersBuilder()
                .totalCount(from.totalCount())
                .runners(from.runners());
    }

    public GitHubRunnersBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubRunnersBuilder runners(final List<GitHubRunner> runners) {
        this.runners = runners;
        return this;
    }

    public GitHubRunners build() {
        return new GitHubRunners(totalCount, runners);
    }
}
