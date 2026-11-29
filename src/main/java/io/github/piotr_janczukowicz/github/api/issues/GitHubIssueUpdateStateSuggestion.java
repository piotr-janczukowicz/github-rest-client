package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueUpdateStateSuggestion(
        @Nullable String value,
        @Nullable String stateReason,
        @Nullable Long duplicateIssueId,
        @Nullable String rationale,
        @Nullable Boolean suggest,
        @Nullable GitHubIssueUpdateConfidence confidence,
        @Nullable Boolean ignored,
        @Nullable GitHubIssueUpdateIgnoredReason ignoredReason) {}
