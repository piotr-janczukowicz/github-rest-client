package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubMarketplaceListingPlan(
        String url,
        String accountsUrl,
        long id,
        int number,
        String name,
        String description,
        int monthlyPriceInCents,
        int yearlyPriceInCents,
        GitHubMarketplaceListingPlanPriceModel priceModel,
        boolean hasFreeTrial,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String unitName,
        String state,
        List<String> bullets) {
    public GitHubMarketplaceListingPlan {
        requireNonNull(url, "url");
        requireNonNull(accountsUrl, "accountsUrl");
        requireNonNull(name, "name");
        requireNonNull(description, "description");
        requireNonNull(priceModel, "priceModel");
        requireNonNull(state, "state");
        requireNonNull(bullets, "bullets");
    }
}
