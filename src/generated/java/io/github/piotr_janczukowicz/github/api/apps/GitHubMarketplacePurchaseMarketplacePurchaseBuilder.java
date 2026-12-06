package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMarketplacePurchaseMarketplacePurchaseBuilder {

    private String billingCycle;
    private Instant nextBillingDate;
    private Boolean isInstalled;
    private Integer unitCount;
    private Boolean onFreeTrial;
    private Instant freeTrialEndsOn;
    private Instant updatedAt;
    private GitHubMarketplaceListingPlan plan;

    private GitHubMarketplacePurchaseMarketplacePurchaseBuilder() {}

    public static GitHubMarketplacePurchaseMarketplacePurchaseBuilder builder() {
        return new GitHubMarketplacePurchaseMarketplacePurchaseBuilder();
    }

    public static GitHubMarketplacePurchaseMarketplacePurchaseBuilder builder(final GitHubMarketplacePurchaseMarketplacePurchase from) {
        return new GitHubMarketplacePurchaseMarketplacePurchaseBuilder()
                .billingCycle(from.billingCycle())
                .nextBillingDate(from.nextBillingDate())
                .isInstalled(from.isInstalled())
                .unitCount(from.unitCount())
                .onFreeTrial(from.onFreeTrial())
                .freeTrialEndsOn(from.freeTrialEndsOn())
                .updatedAt(from.updatedAt())
                .plan(from.plan());
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder billingCycle(final String billingCycle) {
        this.billingCycle = billingCycle;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder nextBillingDate(final Instant nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder isInstalled(final Boolean isInstalled) {
        this.isInstalled = isInstalled;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder unitCount(final Integer unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder onFreeTrial(final Boolean onFreeTrial) {
        this.onFreeTrial = onFreeTrial;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder freeTrialEndsOn(final Instant freeTrialEndsOn) {
        this.freeTrialEndsOn = freeTrialEndsOn;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchaseBuilder plan(final GitHubMarketplaceListingPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubMarketplacePurchaseMarketplacePurchase build() {
        return new GitHubMarketplacePurchaseMarketplacePurchase(billingCycle, nextBillingDate, isInstalled, unitCount, onFreeTrial, freeTrialEndsOn, updatedAt, plan);
    }
}
