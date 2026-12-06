package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreatePagesSitePayload(
        @Nullable GitHubPagesBuildType buildType, @Nullable GitHubCreatePagesSiteSource source) {
    public GitHubCreatePagesSitePayload {
        if (source == null && buildType == null) {
            throw new IllegalArgumentException("at least one of source or buildType is required");
        }
    }
}
