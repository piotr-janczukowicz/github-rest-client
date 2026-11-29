package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubActionsPublicKey(
        String keyId,
        String key,
        @Nullable Long id,
        @Nullable String url,
        @Nullable String title,

        @Nullable Instant createdAt) {
    public GitHubActionsPublicKey {
        requireNonNull(keyId, "keyId");
        requireNonNull(key, "key");
    }
}
