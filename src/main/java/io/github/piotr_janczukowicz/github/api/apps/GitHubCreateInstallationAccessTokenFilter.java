package io.github.piotr_janczukowicz.github.api.apps;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateInstallationAccessTokenFilter(
        @Nullable String clientId) {
    public static GitHubCreateInstallationAccessTokenFilter empty() {
        return GitHubCreateInstallationAccessTokenFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("client_id", clientId).build();
    }
}
