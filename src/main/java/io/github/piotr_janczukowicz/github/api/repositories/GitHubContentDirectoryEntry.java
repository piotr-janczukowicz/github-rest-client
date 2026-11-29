package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubContentDirectoryEntry(
        GitHubContentDirectoryEntryType type,
        long size,
        String name,
        String path,
        @Nullable String content,
        String sha,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gitUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String downloadUrl,
        @JsonProperty("_links") GitHubContentLinks links) {
    public GitHubContentDirectoryEntry {
        requireNonNull(type, "type");
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        requireNonNull(sha, "sha");
        requireNonNull(url, "url");
        requireNonNull(links, "links");
    }
}
