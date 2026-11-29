package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAuthorization(
        long id,
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<String> scopes,
        String token,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String tokenLastEight,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String hashedToken,
        GitHubAuthorizationApp app,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String note,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String noteUrl,
        Instant updatedAt,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String fingerprint,
        @Nullable GitHubSimpleUser user,
        @Nullable GitHubScopedInstallation installation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant expiresAt) {
    public GitHubAuthorization {
        requireNonNull(url, "url");
        requireNonNull(token, "token");
        requireNonNull(app, "app");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(createdAt, "createdAt");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitHubAuthorization[id=" + id + ", url=" + url + ", scopes=" + scopes
                + ", token=<redacted>, tokenLastEight=" + tokenLastEight + ", hashedToken=" + hashedToken + ", app="
                + app + ", note=" + note + ", noteUrl=" + noteUrl + ", updatedAt=" + updatedAt + ", createdAt="
                + createdAt + ", fingerprint=" + fingerprint + ", user=" + user + ", installation=" + installation
                + ", expiresAt=" + expiresAt + "]";
    }
}
