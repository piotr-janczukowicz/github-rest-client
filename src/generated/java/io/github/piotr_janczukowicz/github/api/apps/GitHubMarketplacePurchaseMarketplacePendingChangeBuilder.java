package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMarketplacePurchaseMarketplacePendingChangeBuilder {

    private Boolean isInstalled;
    private Instant effectiveDate;
    private Integer unitCount;
    private Long id;
    private GitHubMarketplaceListingPlan plan;

    private GitHubMarketplacePurchaseMarketplacePendingChangeBuilder() {}

    public static GitHubMarketplacePurchaseMarketplacePendingChangeBuilder builder() {
        return new GitHubMarketplacePurchaseMarketplacePendingChangeBuilder();
    }

    public static GitHubMarketplacePurchaseMarketplacePendingChangeBuilder builder(final GitHubMarketplacePurchaseMarketplacePendingChange from) {
        return new GitHubMarketplacePurchaseMarketplacePendingChangeBuilder()
                .isInstalled(from.isInstalled())
                .effectiveDate(from.effectiveDate())
                .unitCount(from.unitCount())
                .id(from.id())
                .plan(from.plan());
    }

    public GitHubMarketplacePurchaseMarketplacePendingChangeBuilder isInstalled(final Boolean isInstalled) {
        this.isInstalled = isInstalled;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePendingChangeBuilder effectiveDate(final Instant effectiveDate) {
        this.effectiveDate = effectiveDate;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePendingChangeBuilder unitCount(final Integer unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePendingChangeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePendingChangeBuilder plan(final GitHubMarketplaceListingPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePendingChange build() {
        return new GitHubMarketplacePurchaseMarketplacePendingChange(isInstalled, effectiveDate, unitCount, id, plan);
    }
}
