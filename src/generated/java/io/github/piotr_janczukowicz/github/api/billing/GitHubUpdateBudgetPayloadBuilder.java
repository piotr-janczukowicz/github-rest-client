package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateBudgetPayloadBuilder {

    private Integer budgetAmount;
    private Boolean preventFurtherUsage;
    private GitHubUpdateBudgetPayloadBudgetAlerting budgetAlerting;
    private OptionalNull<GitHubUpdateBudgetExpiresAt> expiresAt;

    private GitHubUpdateBudgetPayloadBuilder() {}

    public static GitHubUpdateBudgetPayloadBuilder builder() {
        return new GitHubUpdateBudgetPayloadBuilder();
    }

    public static GitHubUpdateBudgetPayloadBuilder builder(final GitHubUpdateBudgetPayload from) {
        return new GitHubUpdateBudgetPayloadBuilder()
                .budgetAmount(from.budgetAmount())
                .preventFurtherUsage(from.preventFurtherUsage())
                .budgetAlerting(from.budgetAlerting())
                .expiresAt(from.expiresAt());
    }

    public GitHubUpdateBudgetPayloadBuilder budgetAmount(final Integer budgetAmount) {
        this.budgetAmount = budgetAmount;
        return this;
    }

    public GitHubUpdateBudgetPayloadBuilder preventFurtherUsage(final Boolean preventFurtherUsage) {
        this.preventFurtherUsage = preventFurtherUsage;
        return this;
    }

    public GitHubUpdateBudgetPayloadBuilder budgetAlerting(final GitHubUpdateBudgetPayloadBudgetAlerting budgetAlerting) {
        this.budgetAlerting = budgetAlerting;
        return this;
    }

    public GitHubUpdateBudgetPayloadBuilder expiresAt(final OptionalNull<GitHubUpdateBudgetExpiresAt> expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubUpdateBudgetPayload build() {
        return new GitHubUpdateBudgetPayload(budgetAmount, preventFurtherUsage, budgetAlerting, expiresAt);
    }
}
