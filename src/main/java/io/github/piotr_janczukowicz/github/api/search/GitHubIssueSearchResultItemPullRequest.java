package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueSearchResultItemPullRequest(
        @Nullable Instant mergedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String diffUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String patchUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String url) {}
