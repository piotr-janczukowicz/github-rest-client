package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetCostCenterMembershipFilter(GitHubGetCostCenterMembershipResourceType resourceType, String name) {
    public GitHubGetCostCenterMembershipFilter {
        requireNonNull(resourceType, "resourceType");
        requireNotBlank(name, "name");
    }

    public static GitHubGetCostCenterMembershipFilter of(
            final GitHubGetCostCenterMembershipResourceType resourceType, final String name) {
        return GitHubGetCostCenterMembershipFilterBuilder.builder()
                .resourceType(resourceType)
                .name(name)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("resource_type", resourceType, GitHubGetCostCenterMembershipResourceType::value)
                .text("name", name)
                .build();
    }
}
