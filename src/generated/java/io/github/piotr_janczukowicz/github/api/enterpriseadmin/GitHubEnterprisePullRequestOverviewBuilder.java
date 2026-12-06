package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterprisePullRequestOverviewBuilder {

    private int totalPulls;
    private int mergedPulls;
    private int mergeablePulls;
    private int unmergeablePulls;

    private GitHubEnterprisePullRequestOverviewBuilder() {}

    public static GitHubEnterprisePullRequestOverviewBuilder builder() {
        return new GitHubEnterprisePullRequestOverviewBuilder();
    }

    public static GitHubEnterprisePullRequestOverviewBuilder builder(final GitHubEnterprisePullRequestOverview from) {
        return new GitHubEnterprisePullRequestOverviewBuilder()
                .totalPulls(from.totalPulls())
                .mergedPulls(from.mergedPulls())
                .mergeablePulls(from.mergeablePulls())
                .unmergeablePulls(from.unmergeablePulls());
    }

    public GitHubEnterprisePullRequestOverviewBuilder totalPulls(final int totalPulls) {
        this.totalPulls = totalPulls;
        return this;
    }

    public GitHubEnterprisePullRequestOverviewBuilder mergedPulls(final int mergedPulls) {
        this.mergedPulls = mergedPulls;
        return this;
    }

    public GitHubEnterprisePullRequestOverviewBuilder mergeablePulls(final int mergeablePulls) {
        this.mergeablePulls = mergeablePulls;
        return this;
    }

    public GitHubEnterprisePullRequestOverviewBuilder unmergeablePulls(final int unmergeablePulls) {
        this.unmergeablePulls = unmergeablePulls;
        return this;
    }

    public GitHubEnterprisePullRequestOverview build() {
        return new GitHubEnterprisePullRequestOverview(totalPulls, mergedPulls, mergeablePulls, unmergeablePulls);
    }
}
