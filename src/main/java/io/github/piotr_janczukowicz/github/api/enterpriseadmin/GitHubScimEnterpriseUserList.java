package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public record GitHubScimEnterpriseUserList(
        List<GitHubScimEnterpriseUserListSchemaUrn> schemas,
        @JsonProperty("totalResults") int totalResults,
        @JsonProperty("Resources") List<GitHubScimEnterpriseUserResponse> resources,
        @JsonProperty("startIndex") int startIndex,
        @JsonProperty("itemsPerPage") int itemsPerPage) {
    public GitHubScimEnterpriseUserList {
        requireNonNull(schemas, "schemas");
        requireNonNull(resources, "resources");
    }
}
