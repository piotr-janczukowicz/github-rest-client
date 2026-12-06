package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCreateOrganizationBudgetPayloadBuilder {

    private Integer budgetAmount;
    private Boolean preventFurtherUsage;
    private GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting;
    private GitHubCreateOrganizationBudgetBudgetScope budgetScope;
    private String budgetEntityName;
    private GitHubCreateOrganizationBudgetBudgetType budgetType;
    private String budgetProductSku;
    private String user;
    private LocalDate expiresAt;

    private GitHubCreateOrganizationBudgetPayloadBuilder() {}

    public static GitHubCreateOrganizationBudgetPayloadBuilder builder() {
        return new GitHubCreateOrganizationBudgetPayloadBuilder();
    }

    public static GitHubCreateOrganizationBudgetPayloadBuilder builder(final GitHubCreateOrganizationBudgetPayload from) {
        return new GitHubCreateOrganizationBudgetPayloadBuilder()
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

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetAmount(final Integer budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder preventFurtherUsage(final Boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetAlerting(final GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetScope(final GitHubCreateOrganizationBudgetBudgetScope budgetScope) {
        this.budgetScope = budgetScope;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetEntityName(final String budgetEntityName) {
        this.budgetEntityName = budgetEntityName;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetType(final GitHubCreateOrganizationBudgetBudgetType budgetType) {
        this.budgetType = budgetType;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder budgetProductSku(final String budgetProductSku) {
        this.budgetProductSku = budgetProductSku;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubCreateOrganizationBudgetPayload build() {
        return new GitHubCreateOrganizationBudgetPayload(budgetAmount, preventFurtherUsage, budgetAlerting, budgetScope, budgetEntityName, budgetType, budgetProductSku, user, expiresAt);
    }
}
