package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListAccountsForPlanFilterBuilder {

    private GitHubSort sort;
    private GitHubListAccountsForPlanDirection direction;

    private GitHubListAccountsForPlanFilterBuilder() {}

    public static GitHubListAccountsForPlanFilterBuilder builder() {
        return new GitHubListAccountsForPlanFilterBuilder();
    }

    public static GitHubListAccountsForPlanFilterBuilder builder(final GitHubListAccountsForPlanFilter from) {
        return new GitHubListAccountsForPlanFilterBuilder()
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListAccountsForPlanFilterBuilder sort(final GitHubSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAccountsForPlanFilterBuilder direction(final GitHubListAccountsForPlanDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAccountsForPlanFilter build() {
        return new GitHubListAccountsForPlanFilter(sort, direction);
    }
}
