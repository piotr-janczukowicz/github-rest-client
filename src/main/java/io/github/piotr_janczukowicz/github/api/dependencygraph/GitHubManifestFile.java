package io.github.piotr_janczukowicz.github.api.dependencygraph;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubManifestFile(@Nullable String sourceLocation) {}
