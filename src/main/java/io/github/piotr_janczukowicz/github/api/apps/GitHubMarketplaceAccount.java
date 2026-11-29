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
public record GitHubMarketplaceAccount(
        String url,
        long id,
        String type,
        @Nullable String nodeId,
        String login,
        @Nullable String email,
        @Nullable String organizationBillingEmail) {
    public GitHubMarketplaceAccount {
        requireNonNull(url, "url");
        requireNonNull(type, "type");
        requireNonNull(login, "login");
    }
}
