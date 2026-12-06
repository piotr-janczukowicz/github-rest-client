package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryPermissions(
        @Nullable Boolean pull,
        @Nullable Boolean triage,
        @Nullable Boolean push,
        @Nullable Boolean maintain,
        @Nullable Boolean admin) {}
