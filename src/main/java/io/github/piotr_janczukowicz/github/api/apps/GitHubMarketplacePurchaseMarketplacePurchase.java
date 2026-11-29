package io.github.piotr_janczukowicz.github.api.apps;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubMarketplacePurchaseMarketplacePurchase(
        @Nullable String billingCycle,
        @Nullable String nextBillingDate,
        @Nullable Boolean isInstalled,
        @Nullable Integer unitCount,
        @Nullable Boolean onFreeTrial,

        @Nullable Instant freeTrialEndsOn,

        @Nullable Instant updatedAt,

        @Nullable GitHubMarketplaceListingPlan plan) {}
