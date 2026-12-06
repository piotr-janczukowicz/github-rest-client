package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubUserMarketplacePurchaseBuilder {

    private String billingCycle;
    private Instant nextBillingDate;
    private Integer unitCount;
    private boolean onFreeTrial;
    private Instant freeTrialEndsOn;
    private Instant updatedAt;
    private GitHubMarketplaceAccount account;
    private GitHubMarketplaceListingPlan plan;

    private GitHubUserMarketplacePurchaseBuilder() {}

    public static GitHubUserMarketplacePurchaseBuilder builder() {
        return new GitHubUserMarketplacePurchaseBuilder();
    }

    public static GitHubUserMarketplacePurchaseBuilder builder(final GitHubUserMarketplacePurchase from) {
        return new GitHubUserMarketplacePurchaseBuilder()
                .billingCycle(from.billingCycle())
                .nextBillingDate(from.nextBillingDate())
                .unitCount(from.unitCount())
                .onFreeTrial(from.onFreeTrial())
                .freeTrialEndsOn(from.freeTrialEndsOn())
                .updatedAt(from.updatedAt())
                .account(from.account())
                .plan(from.plan());
    }

    public GitHubUserMarketplacePurchaseBuilder billingCycle(final String billingCycle) {
        this.billingCycle = billingCycle;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder nextBillingDate(final Instant nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder unitCount(final Integer unitCount) {
        this.unitCount = unitCount;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder onFreeTrial(final boolean onFreeTrial) {
        this.onFreeTrial = onFreeTrial;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder freeTrialEndsOn(final Instant freeTrialEndsOn) {
        this.freeTrialEndsOn = freeTrialEndsOn;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder account(final GitHubMarketplaceAccount account) {
        this.account = account;
        return this;
    }

    public GitHubUserMarketplacePurchaseBuilder plan(final GitHubMarketplaceListingPlan plan) {
        this.plan = plan;
        return this;
    }

    public GitHubUserMarketplacePurchase build() {
        return new GitHubUserMarketplacePurchase(billingCycle, nextBillingDate, unitCount, onFreeTrial, freeTrialEndsOn, updatedAt, account, plan);
    }
}
