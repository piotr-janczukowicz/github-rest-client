package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleMergeQueueBuilder {

    private GitHubRepositoryRuleMergeQueueType type;
    private GitHubRepositoryRuleMergeQueueParameters parameters;

    private GitHubRepositoryRuleMergeQueueBuilder() {}

    public static GitHubRepositoryRuleMergeQueueBuilder builder() {
        return new GitHubRepositoryRuleMergeQueueBuilder();
    }

    public static GitHubRepositoryRuleMergeQueueBuilder builder(final GitHubRepositoryRuleMergeQueue from) {
        return new GitHubRepositoryRuleMergeQueueBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleMergeQueueBuilder type(final GitHubRepositoryRuleMergeQueueType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMergeQueueBuilder parameters(final GitHubRepositoryRuleMergeQueueParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMergeQueue build() {
        return new GitHubRepositoryRuleMergeQueue(type, parameters);
    }
}
