package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateOrUpdateSecretForAuthenticatedUserPayload(
        @Nullable String encryptedValue,
        String keyId,
        @Nullable List<String> selectedRepositoryIds) {
    public GitHubCreateOrUpdateSecretForAuthenticatedUserPayload {
        requireMatches(encryptedValue, GitHubSchemaPatterns.ENCRYPTED_VALUE, "encryptedValue");
        requireNonNull(keyId, "keyId");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateOrUpdateSecretForAuthenticatedUserPayload[encryptedValue=<redacted>, keyId=" + keyId
                + ", selectedRepositoryIds=" + selectedRepositoryIds + "]";
    }
}
