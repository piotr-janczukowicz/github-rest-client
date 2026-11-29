package io.github.piotr_janczukowicz.github.api.deploykeys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeployKey(
        long id,
        String key,
        String url,
        String title,
        boolean verified,

        Instant createdAt,

        boolean readOnly,
        @Nullable String addedBy,
        @Nullable Instant lastUsed,
        @Nullable Boolean enabled) {
    public GitHubDeployKey {
        requireNonNull(key, "key");
        requireNonNull(url, "url");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
    }
}
