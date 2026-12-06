package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleMergeQueueParametersBuilder {

    private int checkResponseTimeoutMinutes;
    private GitHubRepositoryRuleMergeQueueGroupingStrategy groupingStrategy;
    private int maxEntriesToBuild;
    private int maxEntriesToMerge;
    private GitHubRepositoryRuleMergeQueueMergeMethod mergeMethod;
    private int minEntriesToMerge;
    private int minEntriesToMergeWaitMinutes;

    private GitHubRepositoryRuleMergeQueueParametersBuilder() {}

    public static GitHubRepositoryRuleMergeQueueParametersBuilder builder() {
        return new GitHubRepositoryRuleMergeQueueParametersBuilder();
    }

    public static GitHubRepositoryRuleMergeQueueParametersBuilder builder(final GitHubRepositoryRuleMergeQueueParameters from) {
        return new GitHubRepositoryRuleMergeQueueParametersBuilder()
                .checkResponseTimeoutMinutes(from.checkResponseTimeoutMinutes())
                .groupingStrategy(from.groupingStrategy())
                .maxEntriesToBuild(from.maxEntriesToBuild())
                .maxEntriesToMerge(from.maxEntriesToMerge())
                .mergeMethod(from.mergeMethod())
                .minEntriesToMerge(from.minEntriesToMerge())
                .minEntriesToMergeWaitMinutes(from.minEntriesToMergeWaitMinutes());
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder checkResponseTimeoutMinutes(final int checkResponseTimeoutMinutes) {
        this.checkResponseTimeoutMinutes = checkResponseTimeoutMinutes;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder groupingStrategy(final GitHubRepositoryRuleMergeQueueGroupingStrategy groupingStrategy) {
        this.groupingStrategy = groupingStrategy;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder maxEntriesToBuild(final int maxEntriesToBuild) {
        this.maxEntriesToBuild = maxEntriesToBuild;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder maxEntriesToMerge(final int maxEntriesToMerge) {
        this.maxEntriesToMerge = maxEntriesToMerge;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder mergeMethod(final GitHubRepositoryRuleMergeQueueMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder minEntriesToMerge(final int minEntriesToMerge) {
        this.minEntriesToMerge = minEntriesToMerge;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParametersBuilder minEntriesToMergeWaitMinutes(final int minEntriesToMergeWaitMinutes) {
        this.minEntriesToMergeWaitMinutes = minEntriesToMergeWaitMinutes;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueParameters build() {
        return new GitHubRepositoryRuleMergeQueueParameters(checkResponseTimeoutMinutes, groupingStrategy, maxEntriesToBuild, maxEntriesToMerge, mergeMethod, minEntriesToMerge, minEntriesToMergeWaitMinutes);
    }
}
