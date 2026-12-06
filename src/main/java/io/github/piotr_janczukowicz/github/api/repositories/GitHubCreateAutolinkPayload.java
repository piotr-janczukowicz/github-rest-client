package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateAutolinkPayload(
        String keyPrefix, String urlTemplate, @Nullable Boolean isAlphanumeric) {
    public GitHubCreateAutolinkPayload {
        requireNonNull(keyPrefix, "keyPrefix");
        requireNonNull(urlTemplate, "urlTemplate");
    }
}
