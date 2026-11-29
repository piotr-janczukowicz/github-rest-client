package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodespacesPublicKey(
        String keyId,
        String key,
        @Nullable Long id,
        @Nullable String url,
        @Nullable String title,

        @Nullable Instant createdAt) {
    public GitHubCodespacesPublicKey {
        requireNonNull(keyId, "keyId");
        requireNonNull(key, "key");
    }
}
