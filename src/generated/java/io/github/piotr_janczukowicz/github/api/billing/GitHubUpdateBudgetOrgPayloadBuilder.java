package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateBudgetOrgPayloadBuilder {

    private Integer budgetAmount;
    private Boolean preventFurtherUsage;
    private GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting;
    private OptionalNull<GitHubUpdateBudgetOrgExpiresAt> expiresAt;

    private GitHubUpdateBudgetOrgPayloadBuilder() {}

    public static GitHubUpdateBudgetOrgPayloadBuilder builder() {
        return new GitHubUpdateBudgetOrgPayloadBuilder();
    }

    public static GitHubUpdateBudgetOrgPayloadBuilder builder(final GitHubUpdateBudgetOrgPayload from) {
        return new GitHubUpdateBudgetOrgPayloadBuilder()
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetAlerting(from.budgetAlerting())
                .expiresAt(from.expiresAt());
    }

    public GitHubUpdateBudgetOrgPayloadBuilder budgetAmount(final Integer budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubUpdateBudgetOrgPayloadBuilder preventFurtherUsage(final Boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubUpdateBudgetOrgPayloadBuilder budgetAlerting(final GitHubCreateOrganizationBudgetBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubUpdateBudgetOrgPayloadBuilder expiresAt(final OptionalNull<GitHubUpdateBudgetOrgExpiresAt> expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubUpdateBudgetOrgPayload build() {
        return new GitHubUpdateBudgetOrgPayload(budgetAmount, preventFurtherUsage, budgetAlerting, expiresAt);
    }
}
