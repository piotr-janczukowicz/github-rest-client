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
public record GitHubRepoMachinesForAuthenticatedUserFilter(
        @Nullable String location,
        @Nullable String clientIp,
        @Nullable String ref) {
    public static GitHubRepoMachinesForAuthenticatedUserFilter empty() {
        return GitHubRepoMachinesForAuthenticatedUserFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("location", location)
                .text("client_ip", clientIp)
                .text("ref", ref)
                .build();
    }
}
