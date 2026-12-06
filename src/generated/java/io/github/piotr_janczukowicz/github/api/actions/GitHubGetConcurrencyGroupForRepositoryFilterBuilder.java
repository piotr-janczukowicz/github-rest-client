package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetConcurrencyGroupForRepositoryFilterBuilder {

    private Integer aheadOfRun;
    private Integer aheadOfJob;

    private GitHubGetConcurrencyGroupForRepositoryFilterBuilder() {}

    public static GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder() {
        return new GitHubGetConcurrencyGroupForRepositoryFilterBuilder();
    }

    public static GitHubGetConcurrencyGroupForRepositoryFilterBuilder builder(final GitHubGetConcurrencyGroupForRepositoryFilter from) {
        return new GitHubGetConcurrencyGroupForRepositoryFilterBuilder()
                .aheadOfRun(from.aheadOfRun())
                .aheadOfJob(from.aheadOfJob());
    }

    public GitHubGetConcurrencyGroupForRepositoryFilterBuilder aheadOfRun(final Integer aheadOfRun) {
        this.aheadOfRun = aheadOfRun;
        return this;
    }

    public GitHubGetConcurrencyGroupForRepositoryFilterBuilder aheadOfJob(final Integer aheadOfJob) {
        this.aheadOfJob = aheadOfJob;
        return this;
    }

    public GitHubGetConcurrencyGroupForRepositoryFilter build() {
        return new GitHubGetConcurrencyGroupForRepositoryFilter(aheadOfRun, aheadOfJob);
    }
}
