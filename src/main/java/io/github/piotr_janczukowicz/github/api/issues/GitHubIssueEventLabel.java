package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueEventLabel(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String color) {}
