package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsCache(
        @Nullable Long id,
        @Nullable String ref,
        @Nullable String key,
        @Nullable String version,
        @Nullable Instant lastAccessedAt,
        @Nullable Instant createdAt,
        @Nullable Long sizeInBytes) {}
