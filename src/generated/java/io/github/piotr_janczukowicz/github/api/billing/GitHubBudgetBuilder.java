package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.Map;

@Generated
public final class GitHubBudgetBuilder {

    private String id;
    private GitHubBudgetBudgetType budgetType;
    private int budgetAmount;
    private boolean preventFurtherUsage;
    private GitHubBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private String budgetEntityId;
    private String user;
    private Double consumedAmount;
    private Map<String, GitHubBudgetThresholdsValue> budgetThresholds;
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
                .budgetEntityId(from.budgetEntityId())
                .user(from.user())
                .consumedAmount(from.consumedAmount())
                .budgetThresholds(from.budgetThresholds())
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

    public GitHubBudgetBuilder budgetEntityId(final String budgetEntityId) {
        this.budgetEntityId = budgetEntityId;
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

    public GitHubBudgetBuilder budgetThresholds(final Map<String, GitHubBudgetThresholdsValue> budgetThresholds) {
        this.budgetThresholds = budgetThresholds;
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
        return new GitHubBudget(id, budgetType, budgetAmount, preventFurtherUsage, budgetScope, budgetEntityName, budgetEntityId, user, consumedAmount, budgetThresholds, budgetProductSku, budgetAlerting, expiresAt);
    }
}
