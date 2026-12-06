package io.github.piotr_janczukowicz.github.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateReleaseAssetPayload(
        @Nullable String name,
        @Nullable String label,
        @Nullable String state) {}
