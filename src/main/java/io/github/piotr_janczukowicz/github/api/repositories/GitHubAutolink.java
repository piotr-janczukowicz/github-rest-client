package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAutolink(
        long id,
        String keyPrefix,
        String urlTemplate,
        boolean isAlphanumeric,
        @Nullable Instant updatedAt) {
    public GitHubAutolink {
        requireNonNull(keyPrefix, "keyPrefix");
        requireNonNull(urlTemplate, "urlTemplate");
    }
}
