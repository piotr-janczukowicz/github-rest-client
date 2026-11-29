package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubIssueSuggestion(
        long id,
        long issueId,
        GitHubIssueSuggestionAction action,
        GitHubIssueSuggestionState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long targetId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueSuggestionTargetValue targetValue,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String rationale,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueSuggestionConfidence confidence,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long actorId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long issueEventId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long resolvedBy,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubIssueSuggestion {
        requireNonNull(action, "action");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
