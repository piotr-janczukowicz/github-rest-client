package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCredentialAuthorization(
        String login,
        long credentialId,
        GitHubCredentialAuthorizationCredentialType credentialType,
        @Nullable String tokenLastEight,
        Instant credentialAuthorizedAt,
        @Nullable List<String> scopes,
        @Nullable String fingerprint,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant credentialAccessedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long authorizedCredentialId,
        @Nullable String authorizedCredentialTitle,
        @Nullable String authorizedCredentialNote,
        @Nullable Instant authorizedCredentialExpiresAt) {
    public GitHubCredentialAuthorization {
        requireNonNull(login, "login");
        requireNonNull(credentialType, "credentialType");
        requireNonNull(credentialAuthorizedAt, "credentialAuthorizedAt");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code authorizedCredentialTitle}, {@code authorizedCredentialNote} redacted
     */
    @Override
    public String toString() {
        return "GitHubCredentialAuthorization[login=" + login + ", credentialId=" + credentialId + ", credentialType="
                + credentialType + ", tokenLastEight=" + tokenLastEight + ", credentialAuthorizedAt="
                + credentialAuthorizedAt + ", scopes=" + scopes + ", fingerprint=" + fingerprint
                + ", credentialAccessedAt=" + credentialAccessedAt + ", authorizedCredentialId="
                + authorizedCredentialId
                + ", authorizedCredentialTitle=<redacted>, authorizedCredentialNote=<redacted>, authorizedCredentialExpiresAt="
                + authorizedCredentialExpiresAt + "]";
    }
}
