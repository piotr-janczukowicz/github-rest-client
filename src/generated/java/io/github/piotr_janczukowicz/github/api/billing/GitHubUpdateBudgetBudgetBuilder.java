package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubUpdateBudgetBudgetBuilder {

    private String id;
    private GitHubBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private String user;
    private Double consumedAmount;
    private Integer budgetAmount;
    private Boolean preventFurtherUsage;
    private String budgetProductSku;
    private GitHubBudgetBudgetType budgetType;
    private GitHubUpdateBudgetBudgetBudgetAlerting budgetAlerting;
    private LocalDate expiresAt;

    private GitHubUpdateBudgetBudgetBuilder() {}

    public static GitHubUpdateBudgetBudgetBuilder builder() {
        return new GitHubUpdateBudgetBudgetBuilder();
    }

    public static GitHubUpdateBudgetBudgetBuilder builder(final GitHubUpdateBudgetBudget from) {
        return new GitHubUpdateBudgetBudgetBuilder()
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

    public GitHubUpdateBudgetBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetScope(final GitHubBudgetBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder consumedAmount(final Double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetAmount(final Integer budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder preventFurtherUsage(final Boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetType(final GitHubBudgetBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder budgetAlerting(final GitHubUpdateBudgetBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubUpdateBudgetBudgetBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubUpdateBudgetBudget build() {
        return new GitHubUpdateBudgetBudget(id, budgetScope, budgetEntityName, user, consumedAmount, budgetAmount, preventFurtherUsage, budgetProductSku, budgetType, budgetAlerting, expiresAt);
    }
}
