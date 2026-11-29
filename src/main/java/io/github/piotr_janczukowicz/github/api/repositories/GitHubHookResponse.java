package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubHookResponse(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer code,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String message) {}
