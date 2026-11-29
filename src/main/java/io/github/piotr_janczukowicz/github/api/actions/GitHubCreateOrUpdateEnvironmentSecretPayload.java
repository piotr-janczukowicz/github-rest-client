package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrUpdateEnvironmentSecretPayload(String encryptedValue, String keyId) {
    public GitHubCreateOrUpdateEnvironmentSecretPayload {
        requireNonNull(encryptedValue, "encryptedValue");
        requireMatches(encryptedValue, GitHubSchemaPatterns.ENCRYPTED_VALUE, "encryptedValue");
        requireNonNull(keyId, "keyId");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code encryptedValue} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateOrUpdateEnvironmentSecretPayload[encryptedValue=<redacted>, keyId=" + keyId + "]";
    }
}
