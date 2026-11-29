package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubListProvisionedGroupsEnterpriseFilter(
        @Nullable String filter,
        @JsonProperty("excludedAttributes") @Nullable String excludedAttributes) {
    public static GitHubListProvisionedGroupsEnterpriseFilter empty() {
        return GitHubListProvisionedGroupsEnterpriseFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("filter", filter)
                .text("excludedAttributes", excludedAttributes)
                .build();
    }
}
