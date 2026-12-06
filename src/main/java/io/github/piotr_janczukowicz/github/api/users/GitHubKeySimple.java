package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubKeySimple(
        long id,
        String key,
        @Nullable Instant createdAt,
        @Nullable Instant lastUsed) {
    public GitHubKeySimple {
        requireNonNull(key, "key");
    }
}
