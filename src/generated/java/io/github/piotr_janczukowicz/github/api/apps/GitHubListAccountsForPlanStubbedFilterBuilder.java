package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAccountsForPlanStubbedFilterBuilder {

    private GitHubSort sort;
    private GitHubListAccountsForPlanDirection direction;

    private GitHubListAccountsForPlanStubbedFilterBuilder() {}

    public static GitHubListAccountsForPlanStubbedFilterBuilder builder() {
        return new GitHubListAccountsForPlanStubbedFilterBuilder();
    }

    public static GitHubListAccountsForPlanStubbedFilterBuilder builder(final GitHubListAccountsForPlanStubbedFilter from) {
        return new GitHubListAccountsForPlanStubbedFilterBuilder()
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListAccountsForPlanStubbedFilterBuilder sort(final GitHubSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAccountsForPlanStubbedFilterBuilder direction(final GitHubListAccountsForPlanDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAccountsForPlanStubbedFilter build() {
        return new GitHubListAccountsForPlanStubbedFilter(sort, direction);
    }
}
