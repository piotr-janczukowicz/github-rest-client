package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueSearchResultItemLabel(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable String name,
        @Nullable String color,
        @JsonProperty("default") @Nullable Boolean defaultValue,
        @Nullable String description,
        @Nullable Instant archivedAt,
        @Nullable GitHubSimpleUser archivedBy) {}
