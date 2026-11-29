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
public record GitHubCreateOrUpdateOrgSecretPayload(
        @Nullable String encryptedValue,
        @Nullable String keyId,
        GitHubCodespacesSecretVisibility visibility,
        @Nullable List<Long> selectedRepositoryIds) {
    public GitHubCreateOrUpdateOrgSecretPayload {
        requireMatches(encryptedValue, GitHubSchemaPatterns.ENCRYPTED_VALUE, "encryptedValue");
        requireNonNull(visibility, "visibility");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateOrUpdateOrgSecretPayload[encryptedValue=<redacted>, keyId=" + keyId + ", visibility="
                + visibility + ", selectedRepositoryIds=" + selectedRepositoryIds + "]";
    }
}
