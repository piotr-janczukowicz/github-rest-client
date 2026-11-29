package io.github.piotr_janczukowicz.github.api.codespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPreFlightWithRepoForAuthenticatedUserFilter(
        @Nullable String ref, @Nullable String clientIp) {
    public static GitHubPreFlightWithRepoForAuthenticatedUserFilter empty() {
        return GitHubPreFlightWithRepoForAuthenticatedUserFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .text("client_ip", clientIp)
                .build();
    }
}
