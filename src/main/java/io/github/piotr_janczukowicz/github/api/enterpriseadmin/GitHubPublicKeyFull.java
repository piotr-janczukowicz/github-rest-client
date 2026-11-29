package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubPublicKeyFull(
        long id,
        String key,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long userId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long repositoryId,
        String url,
        String title,
        boolean readOnly,
        boolean verified,
        Instant createdAt,
        @Nullable String addedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant lastUsed,
        @Nullable Boolean enabled) {
    public GitHubPublicKeyFull {
        requireNonNull(key, "key");
        requireNonNull(url, "url");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
    }
}
