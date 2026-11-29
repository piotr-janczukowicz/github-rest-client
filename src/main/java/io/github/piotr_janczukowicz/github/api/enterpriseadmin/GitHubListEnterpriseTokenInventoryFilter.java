package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
@Deprecated
public record GitHubListEnterpriseTokenInventoryFilter(
        @Nullable String tokenTypes,
        @Nullable GitHubListEnterpriseTokenInventoryAuthorizationState authorizationState,
        @Nullable String owner,
        @Nullable String organization,
        @Nullable String application) {
    public static GitHubListEnterpriseTokenInventoryFilter empty() {
        return GitHubListEnterpriseTokenInventoryFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("token_types", tokenTypes)
                .value(
                        "authorization_state",
                        authorizationState,
                        GitHubListEnterpriseTokenInventoryAuthorizationState::value)
                .text("owner", owner)
                .text("organization", organization)
                .text("application", application)
                .build();
    }
}
