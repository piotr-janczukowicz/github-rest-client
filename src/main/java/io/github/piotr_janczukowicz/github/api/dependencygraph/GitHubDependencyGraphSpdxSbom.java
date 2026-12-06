package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependencyGraphSpdxSbom(GitHubSpdxSbom sbom) {
    public GitHubDependencyGraphSpdxSbom {
        requireNonNull(sbom, "sbom");
    }
}
