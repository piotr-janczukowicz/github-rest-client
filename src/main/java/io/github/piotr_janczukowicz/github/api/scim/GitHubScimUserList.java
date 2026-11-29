package io.github.piotr_janczukowicz.github.api.scim;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubScimUserList(
        List<String> schemas,

        @JsonProperty(value = "totalResults", required = true)
        int totalResults,

        @JsonProperty("itemsPerPage") int itemsPerPage,
        @JsonProperty("startIndex") int startIndex,
        @JsonProperty("Resources") List<GitHubScimUser> resources) {
    public GitHubScimUserList {
        requireNonEmpty(schemas, "schemas");
        requireNonNull(resources, "resources");
    }
}
