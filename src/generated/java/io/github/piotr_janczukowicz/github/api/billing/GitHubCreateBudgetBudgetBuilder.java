package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCreateBudgetBudgetBuilder {

    private String id;
    private GitHubBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private String user;
    private Double consumedAmount;
    private Integer budgetAmount;
    private Boolean preventFurtherUsage;
    private String budgetProductSku;
    private GitHubBudgetBudgetType budgetType;
    private GitHubCreateBudgetBudgetBudgetAlerting budgetAlerting;
    private LocalDate expiresAt;

    private GitHubCreateBudgetBudgetBuilder() {}

    public static GitHubCreateBudgetBudgetBuilder builder() {
        return new GitHubCreateBudgetBudgetBuilder();
    }

    public static GitHubCreateBudgetBudgetBuilder builder(final GitHubCreateBudgetBudget from) {
        return new GitHubCreateBudgetBudgetBuilder()
                .id(from.id())
                .budgetScope(from.budgetScope())
                .budgetEntityName(from.budgetEntityName())
                .user(from.user())
                .consumedAmount(from.consumedAmount())
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetProductSku(from.budgetProductSku())
                .budgetType(from.budgetType())
                .budgetAlerting(from.budgetAlerting())
                .expiresAt(from.expiresAt());
    }

    public GitHubCreateBudgetBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetScope(final GitHubBudgetBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder consumedAmount(final Double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetAmount(final Integer budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder preventFurtherUsage(final Boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetType(final GitHubBudgetBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder budgetAlerting(final GitHubCreateBudgetBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubCreateBudgetBudgetBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubCreateBudgetBudget build() {
        return new GitHubCreateBudgetBudget(id, budgetScope, budgetEntityName, user, consumedAmount, budgetAmount, preventFurtherUsage, budgetProductSku, budgetType, budgetAlerting, expiresAt);
    }
}
