package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryPermissions(
        @Nullable Boolean pull,
        @Nullable Boolean triage,
        @Nullable Boolean push,
        @Nullable Boolean maintain,
        @Nullable Boolean admin) {}
