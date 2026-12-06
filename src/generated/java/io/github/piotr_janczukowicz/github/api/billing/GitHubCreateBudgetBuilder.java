package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateBudgetBuilder {

    private String message;
    private GitHubCreateBudgetBudget budget;

    private GitHubCreateBudgetBuilder() {}

    public static GitHubCreateBudgetBuilder builder() {
        return new GitHubCreateBudgetBuilder();
    }

    public static GitHubCreateBudgetBuilder builder(final GitHubCreateBudget from) {
        return new GitHubCreateBudgetBuilder()
                .message(from.message())
                .budget(from.budget());
    }

    public GitHubCreateBudgetBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateBudgetBuilder budget(final GitHubCreateBudgetBudget budget) {
        this.budget = budget;
        return this;
    }

    public GitHubCreateBudget build() {
        return new GitHubCreateBudget(message, budget);
    }
}
