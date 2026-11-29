package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubMarketplacePurchase(
        String url,
        String type,
        long id,
        String login,
        @Nullable String organizationBillingEmail,
        @Nullable String email,
        @Nullable GitHubMarketplacePurchaseMarketplacePendingChange marketplacePendingChange,
        GitHubMarketplacePurchaseMarketplacePurchase marketplacePurchase) {
    public GitHubMarketplacePurchase {
        requireNonNull(url, "url");
        requireNonNull(type, "type");
        requireNonNull(login, "login");
        requireNonNull(marketplacePurchase, "marketplacePurchase");
    }
}
