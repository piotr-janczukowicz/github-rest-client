package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetAllBudgetsBuilder {

    private List<GitHubBudget> budgets;
    private String user;
    private GitHubGetAllBudgetsEffectiveBudget effectiveBudget;
    private Boolean hasNextPage;
    private Integer totalCount;

    private GitHubGetAllBudgetsBuilder() {}

    public static GitHubGetAllBudgetsBuilder builder() {
        return new GitHubGetAllBudgetsBuilder();
    }

    public static GitHubGetAllBudgetsBuilder builder(final GitHubGetAllBudgets from) {
        return new GitHubGetAllBudgetsBuilder()
                .budgets(from.budgets())
                .user(from.user())
                .effectiveBudget(from.effectiveBudget())
                .hasNextPage(from.hasNextPage())
                .totalCount(from.totalCount());
    }

    public GitHubGetAllBudgetsBuilder budgets(final List<GitHubBudget> budgets) {
        this.budgets = budgets;
        return this;
    }

    public GitHubGetAllBudgetsBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetAllBudgetsBuilder effectiveBudget(final GitHubGetAllBudgetsEffectiveBudget effectiveBudget) {
        this.effectiveBudget = effectiveBudget;
        return this;
    }

    public GitHubGetAllBudgetsBuilder hasNextPage(final Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetAllBudgetsBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubGetAllBudgets build() {
        return new GitHubGetAllBudgets(budgets, user, effectiveBudget, hasNextPage, totalCount);
    }
}
