package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubBudgetBuilder {

    private String id;
    private GitHubBudgetBudgetType budgetType;
    private int budgetAmount;
    private boolean preventFurtherUsage;
    private GitHubBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private String user;
    private Double consumedAmount;
    private String budgetProductSku;
    private GitHubBudgetBudgetAlerting budgetAlerting;
    private LocalDate expiresAt;

    private GitHubBudgetBuilder() {}

    public static GitHubBudgetBuilder builder() {
        return new GitHubBudgetBuilder();
    }

    public static GitHubBudgetBuilder builder(final GitHubBudget from) {
        return new GitHubBudgetBuilder()
                .id(from.id())
                .budgetType(from.budgetType())
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetScope(from.budgetScope())
                .budgetEntityName(from.budgetEntityName())
                .user(from.user())
                .consumedAmount(from.consumedAmount())
                .budgetProductSku(from.budgetProductSku())
                .budgetAlerting(from.budgetAlerting())
                .expiresAt(from.expiresAt());
    }

    public GitHubBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubBudgetBuilder budgetType(final GitHubBudgetBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubBudgetBuilder budgetAmount(final int budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubBudgetBuilder preventFurtherUsage(final boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubBudgetBuilder budgetScope(final GitHubBudgetBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubBudgetBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubBudgetBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubBudgetBuilder consumedAmount(final Double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubBudgetBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubBudgetBuilder budgetAlerting(final GitHubBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubBudgetBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubBudget build() {
        return new GitHubBudget(id, budgetType, budgetAmount, preventFurtherUsage, budgetScope, budgetEntityName, user, consumedAmount, budgetProductSku, budgetAlerting, expiresAt);
    }
}
