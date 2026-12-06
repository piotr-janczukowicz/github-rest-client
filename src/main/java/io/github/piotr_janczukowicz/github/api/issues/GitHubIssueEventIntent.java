package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubIssueEventIntent(
        @Nullable String rationale, @Nullable GitHubIssueSuggestionConfidence confidence) {}
