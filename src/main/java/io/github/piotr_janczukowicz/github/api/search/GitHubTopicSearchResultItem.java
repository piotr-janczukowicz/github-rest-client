package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTopicSearchResultItem(
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String displayName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String shortDescription,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String createdBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String released,
        Instant createdAt,
        Instant updatedAt,
        boolean featured,
        boolean curated,
        double score,
        @Nullable Integer repositoryCount,
        @Nullable String logoUrl,
        @Nullable List<GitHubSearchTextMatchItem> textMatches,
        @Nullable List<GitHubTopicSearchResultItemRelatedTopic> related,
        @Nullable List<GitHubTopicSearchResultItemRelatedTopic> aliases) {
    public GitHubTopicSearchResultItem {
        requireNonNull(name, "name");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
