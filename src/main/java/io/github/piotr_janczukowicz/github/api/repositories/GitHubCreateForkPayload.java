package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateForkPayload(
        @Nullable String organization,
        @Nullable String name,
        @Nullable Boolean defaultBranchOnly) {}
