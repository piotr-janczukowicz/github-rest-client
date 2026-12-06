package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSearchLabelsFilterBuilder {

    private long repositoryId;
    private String q;
    private GitHubLabelSearchSort sort;
    private GitHubSearchOrder order;

    private GitHubSearchLabelsFilterBuilder() {}

    public static GitHubSearchLabelsFilterBuilder builder() {
        return new GitHubSearchLabelsFilterBuilder();
    }

    public static GitHubSearchLabelsFilterBuilder builder(final GitHubSearchLabelsFilter from) {
        return new GitHubSearchLabelsFilterBuilder()
                .repositoryId(from.repositoryId())
                .q(from.q())
                .sort(from.sort())
                .order(from.order());
    }

    public GitHubSearchLabelsFilterBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubSearchLabelsFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitHubSearchLabelsFilterBuilder sort(final GitHubLabelSearchSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubSearchLabelsFilterBuilder order(final GitHubSearchOrder order) {
        this.order = order;
        return this;
    }

    public GitHubSearchLabelsFilter build() {
        return new GitHubSearchLabelsFilter(repositoryId, q, sort, order);
    }
}
