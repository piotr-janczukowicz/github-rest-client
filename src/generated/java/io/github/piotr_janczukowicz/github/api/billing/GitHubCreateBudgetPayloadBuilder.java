package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCreateBudgetPayloadBuilder {

    private int budgetAmount;
    private boolean preventFurtherUsage;
    private GitHubCreateBudgetPayloadBudgetAlerting budgetAlerting;
    private GitHubCreateBudgetPayloadBudgetScope budgetScope;
    private String budgetEntityName;
    private GitHubCreateBudgetPayloadBudgetType budgetType;
    private String budgetProductSku;
    private String user;
    private LocalDate expiresAt;

    private GitHubCreateBudgetPayloadBuilder() {}

    public static GitHubCreateBudgetPayloadBuilder builder() {
        return new GitHubCreateBudgetPayloadBuilder();
    }

    public static GitHubCreateBudgetPayloadBuilder builder(final GitHubCreateBudgetPayload from) {
        return new GitHubCreateBudgetPayloadBuilder()
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetAlerting(from.budgetAlerting())
                .budgetScope(from.budgetScope())
                .budgetEntityName(from.budgetEntityName())
                .budgetType(from.budgetType())
                .budgetProductSku(from.budgetProductSku())
                .user(from.user())
                .expiresAt(from.expiresAt());
    }

    public GitHubCreateBudgetPayloadBuilder budgetAmount(final int budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder preventFurtherUsage(final boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder budgetAlerting(final GitHubCreateBudgetPayloadBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder budgetScope(final GitHubCreateBudgetPayloadBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder budgetType(final GitHubCreateBudgetPayloadBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubCreateBudgetPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubCreateBudgetPayload build() {
        return new GitHubCreateBudgetPayload(budgetAmount, preventFurtherUsage, budgetAlerting, budgetScope, budgetEntityName, budgetType, budgetProductSku, user, expiresAt);
    }
}
