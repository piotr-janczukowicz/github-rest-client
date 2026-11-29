package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSpdxSbomRelationship(
        @JsonProperty("relationshipType") String relationshipType,
        @JsonProperty("spdxElementId") String spdxElementId,
        @JsonProperty("relatedSpdxElement") String relatedSpdxElement) {
    public GitHubSpdxSbomRelationship {
        requireNonNull(relationshipType, "relationshipType");
        requireNonNull(spdxElementId, "spdxElementId");
        requireNonNull(relatedSpdxElement, "relatedSpdxElement");
    }
}
