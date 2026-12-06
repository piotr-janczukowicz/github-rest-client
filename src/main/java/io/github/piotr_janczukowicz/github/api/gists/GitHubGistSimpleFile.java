package io.github.piotr_janczukowicz.github.api.gists;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubGistSimpleFile(
        @Nullable String filename,
        @Nullable String type,
        @Nullable String language,
        @Nullable String rawUrl,
        @Nullable Long size,
        @Nullable Boolean truncated,
        @Nullable String content,
        @Nullable String encoding) {}
