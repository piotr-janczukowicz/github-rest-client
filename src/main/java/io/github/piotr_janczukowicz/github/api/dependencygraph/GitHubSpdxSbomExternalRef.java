package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSpdxSbomExternalRef(
        @JsonProperty("referenceCategory") String referenceCategory,
        @JsonProperty("referenceLocator") String referenceLocator,
        @JsonProperty("referenceType") String referenceType) {
    public GitHubSpdxSbomExternalRef {
        requireNonNull(referenceCategory, "referenceCategory");
        requireNonNull(referenceLocator, "referenceLocator");
        requireNonNull(referenceType, "referenceType");
    }
}
