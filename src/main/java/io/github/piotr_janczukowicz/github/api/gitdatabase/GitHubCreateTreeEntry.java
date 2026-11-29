package io.github.piotr_janczukowicz.github.api.gitdatabase;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateTreeEntry(
        @Nullable String path,
        @Nullable GitHubCreateTreeEntryMode mode,
        @Nullable GitHubCreateTreeEntryType type,
        @Nullable OptionalNull<String> sha,
        @Nullable String content) {}
