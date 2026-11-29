package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubScimEnterpriseGroupList(
        List<GitHubScimEnterpriseGroupListSchemaUrn> schemas,

        @JsonProperty(value = "totalResults", required = true)
        int totalResults,

        @JsonProperty("Resources") List<GitHubScimEnterpriseGroupResponse> resources,
        @JsonProperty("startIndex") int startIndex,
        @JsonProperty("itemsPerPage") int itemsPerPage) {
    public GitHubScimEnterpriseGroupList {
        requireNonNull(schemas, "schemas");
        requireNonNull(resources, "resources");
    }
}
