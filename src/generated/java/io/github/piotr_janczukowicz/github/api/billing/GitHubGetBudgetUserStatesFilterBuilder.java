package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetBudgetUserStatesFilterBuilder {

    private GitHubGetBudgetUserStatesSortOrder sortOrder;
    private String user;
    private Integer thresholdLowerBound;
    private Integer thresholdUpperBound;

    private GitHubGetBudgetUserStatesFilterBuilder() {}

    public static GitHubGetBudgetUserStatesFilterBuilder builder() {
        return new GitHubGetBudgetUserStatesFilterBuilder();
    }

    public static GitHubGetBudgetUserStatesFilterBuilder builder(final GitHubGetBudgetUserStatesFilter from) {
        return new GitHubGetBudgetUserStatesFilterBuilder()
                .sortOrder(from.sortOrder())
                .user(from.user())
                .thresholdLowerBound(from.thresholdLowerBound())
                .thresholdUpperBound(from.thresholdUpperBound());
    }

    public GitHubGetBudgetUserStatesFilterBuilder sortOrder(final GitHubGetBudgetUserStatesSortOrder sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }

    public GitHubGetBudgetUserStatesFilterBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetBudgetUserStatesFilterBuilder thresholdLowerBound(final Integer thresholdLowerBound) {
        this.thresholdLowerBound = thresholdLowerBound;
        return this;
    }

    public GitHubGetBudgetUserStatesFilterBuilder thresholdUpperBound(final Integer thresholdUpperBound) {
        this.thresholdUpperBound = thresholdUpperBound;
        return this;
    }

    public GitHubGetBudgetUserStatesFilter build() {
        return new GitHubGetBudgetUserStatesFilter(sortOrder, user, thresholdLowerBound, thresholdUpperBound);
    }
}
