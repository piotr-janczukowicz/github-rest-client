package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllBudgetsEffectiveBudgetBuilder {

    private String id;
    private int budgetAmount;
    private double consumedAmount;

    private GitHubGetAllBudgetsEffectiveBudgetBuilder() {}

    public static GitHubGetAllBudgetsEffectiveBudgetBuilder builder() {
        return new GitHubGetAllBudgetsEffectiveBudgetBuilder();
    }

    public static GitHubGetAllBudgetsEffectiveBudgetBuilder builder(final GitHubGetAllBudgetsEffectiveBudget from) {
        return new GitHubGetAllBudgetsEffectiveBudgetBuilder()
                .id(from.id())
                .budgetAmount(from.budgetAmount())
                .consumedAmount(from.consumedAmount());
    }

    public GitHubGetAllBudgetsEffectiveBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetAllBudgetsEffectiveBudgetBuilder budgetAmount(final int budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubGetAllBudgetsEffectiveBudgetBuilder consumedAmount(final double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubGetAllBudgetsEffectiveBudget build() {
        return new GitHubGetAllBudgetsEffectiveBudget(id, budgetAmount, consumedAmount);
    }
}
