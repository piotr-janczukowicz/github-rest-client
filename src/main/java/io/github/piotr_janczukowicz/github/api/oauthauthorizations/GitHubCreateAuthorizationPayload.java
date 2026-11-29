package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
@Deprecated
public record GitHubCreateAuthorizationPayload(
        @Nullable OptionalNull<List<String>> scopes,
        @Nullable String note,
        @Nullable String noteUrl,
        @Nullable String clientId,
        @Nullable String clientSecret,
        @Nullable String fingerprint) {
    public GitHubCreateAuthorizationPayload {
        if (scopes != null && scopes.value() != null) {
            scopes = OptionalNull.of(ListUtils.copyOf(scopes.value(), "scopes"));
        }
        requireMaxLength(clientId, 20, "clientId");
        requireMaxLength(clientSecret, 40, "clientSecret");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientSecret} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreateAuthorizationPayload[scopes=" + scopes + ", note=" + note + ", noteUrl=" + noteUrl
                + ", clientId=" + clientId + ", clientSecret=<redacted>, fingerprint=" + fingerprint + "]";
    }
}
