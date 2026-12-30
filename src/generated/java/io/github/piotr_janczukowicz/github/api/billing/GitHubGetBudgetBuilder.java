package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubGetBudgetBuilder {

    private String id;
    private GitHubGetBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private String budgetEntityId;
    private String user;
    private int budgetAmount;
    private boolean preventFurtherUsage;
    private String budgetProductSku;
    private GitHubGetBudgetBudgetType budgetType;
    private GitHubGetBudgetBudgetAlerting budgetAlerting;
    private Double consumedAmount;
    private Map<String, List<String>> budgetThresholds;
    private Boolean hasNextPage;

    private GitHubGetBudgetBuilder() {}

    public static GitHubGetBudgetBuilder builder() {
        return new GitHubGetBudgetBuilder();
    }

    public static GitHubGetBudgetBuilder builder(final GitHubGetBudget from) {
        return new GitHubGetBudgetBuilder()
                .id(from.id())
                .budgetScope(from.budgetScope())
                .budgetEntityName(from.budgetEntityName())
                .budgetEntityId(from.budgetEntityId())
                .user(from.user())
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetProductSku(from.budgetProductSku())
                .budgetType(from.budgetType())
                .budgetAlerting(from.budgetAlerting())
                .consumedAmount(from.consumedAmount())
                .budgetThresholds(from.budgetThresholds())
                .hasNextPage(from.hasNextPage());
    }

    public GitHubGetBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubGetBudgetBuilder budgetScope(final GitHubGetBudgetBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubGetBudgetBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubGetBudgetBuilder budgetEntityId(final String budgetEntityId) {
        this.budgetEntityId = budgetEntityId;
        return this;
    }

    public GitHubGetBudgetBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubGetBudgetBuilder budgetAmount(final int budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubGetBudgetBuilder preventFurtherUsage(final boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubGetBudgetBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubGetBudgetBuilder budgetType(final GitHubGetBudgetBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubGetBudgetBuilder budgetAlerting(final GitHubGetBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubGetBudgetBuilder consumedAmount(final Double consumedAmount) {
        this.consumedAmount = consumedAmount;
        return this;
    }

    public GitHubGetBudgetBuilder budgetThresholds(final Map<String, List<String>> budgetThresholds) {
        this.budgetThresholds = budgetThresholds;
        return this;
    }

    public GitHubGetBudgetBuilder hasNextPage(final Boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
        return this;
    }

    public GitHubGetBudget build() {
        return new GitHubGetBudget(id, budgetScope, budgetEntityName, budgetEntityId, user, budgetAmount, preventFurtherUsage, budgetProductSku, budgetType, budgetAlerting, consumedAmount, budgetThresholds, hasNextPage);
    }
}
