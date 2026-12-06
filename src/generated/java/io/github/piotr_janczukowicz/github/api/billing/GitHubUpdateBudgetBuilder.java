package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateBudgetBuilder {

    private String message;
    private GitHubUpdateBudgetBudget budget;

    private GitHubUpdateBudgetBuilder() {}

    public static GitHubUpdateBudgetBuilder builder() {
        return new GitHubUpdateBudgetBuilder();
    }

    public static GitHubUpdateBudgetBuilder builder(final GitHubUpdateBudget from) {
        return new GitHubUpdateBudgetBuilder()
                .message(from.message())
                .budget(from.budget());
    }

    public GitHubUpdateBudgetBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubUpdateBudgetBuilder budget(final GitHubUpdateBudgetBudget budget) {
        this.budget = budget;
        return this;
    }

    public GitHubUpdateBudget build() {
        return new GitHubUpdateBudget(message, budget);
    }
}
