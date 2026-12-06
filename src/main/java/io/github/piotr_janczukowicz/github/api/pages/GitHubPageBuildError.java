package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPageBuildError(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String message) {}
