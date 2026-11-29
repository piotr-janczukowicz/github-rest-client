package io.github.piotr_janczukowicz.github.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateReleaseAssetPayload(
        @Nullable String name,
        @Nullable String label,
        @Nullable String state) {}
