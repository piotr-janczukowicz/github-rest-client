package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateIssueLabelDetails(
        @Nullable Long id,
        @Nullable String name,
        @Nullable OptionalNull<String> description,
        @Nullable OptionalNull<String> color)
        implements GitHubCreateIssueLabel {}
