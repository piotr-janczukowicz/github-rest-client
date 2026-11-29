package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubFileCommitContent(
        @Nullable String name,
        @Nullable String path,
        @Nullable String sha,
        @Nullable Long size,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String gitUrl,
        @Nullable String downloadUrl,
        @Nullable String type,
        @JsonProperty("_links") @Nullable GitHubFileCommitContentLinks links) {}
