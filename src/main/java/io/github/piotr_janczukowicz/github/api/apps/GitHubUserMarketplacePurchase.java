package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUserMarketplacePurchase(
        String billingCycle,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant nextBillingDate,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer unitCount,
        boolean onFreeTrial,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant freeTrialEndsOn,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        GitHubMarketplaceAccount account,
        GitHubMarketplaceListingPlan plan) {
    public GitHubUserMarketplacePurchase {
        requireNonNull(billingCycle, "billingCycle");
        requireNonNull(account, "account");
        requireNonNull(plan, "plan");
    }
}
