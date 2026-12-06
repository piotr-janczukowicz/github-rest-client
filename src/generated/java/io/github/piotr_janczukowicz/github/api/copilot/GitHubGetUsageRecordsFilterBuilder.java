package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetUsageRecordsFilterBuilder {

    private String phrase;
    private GitHubGetUsageRecordsSortOrder order;

    private GitHubGetUsageRecordsFilterBuilder() {}

    public static GitHubGetUsageRecordsFilterBuilder builder() {
        return new GitHubGetUsageRecordsFilterBuilder();
    }

    public static GitHubGetUsageRecordsFilterBuilder builder(final GitHubGetUsageRecordsFilter from) {
        return new GitHubGetUsageRecordsFilterBuilder()
                .phrase(from.phrase())
                .order(from.order());
    }

    public GitHubGetUsageRecordsFilterBuilder phrase(final String phrase) {
        this.phrase = phrase;
        return this;
    }

    public GitHubGetUsageRecordsFilterBuilder order(final GitHubGetUsageRecordsSortOrder order) {
        this.order = order;
        return this;
    }

    public GitHubGetUsageRecordsFilter build() {
        return new GitHubGetUsageRecordsFilter(phrase, order);
    }
}
