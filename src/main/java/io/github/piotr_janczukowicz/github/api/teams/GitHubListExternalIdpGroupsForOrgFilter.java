package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubListExternalIdpGroupsForOrgFilter(
        @Nullable String displayName) {
    public static GitHubListExternalIdpGroupsForOrgFilter empty() {
        return GitHubListExternalIdpGroupsForOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("display_name", displayName).build();
    }
}
