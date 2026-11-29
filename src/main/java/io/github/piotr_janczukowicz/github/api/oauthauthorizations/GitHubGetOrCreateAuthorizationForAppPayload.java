package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubGetOrCreateAuthorizationForAppPayload(
        String clientSecret,
        @Nullable OptionalNull<List<String>> scopes,
        @Nullable String note,
        @Nullable String noteUrl,
        @Nullable String fingerprint) {
    public GitHubGetOrCreateAuthorizationForAppPayload {
        requireNonNull(clientSecret, "clientSecret");
        requireMaxLength(clientSecret, 40, "clientSecret");
        if (scopes != null && scopes.value() != null) {
            scopes = OptionalNull.of(ListUtils.copyOf(scopes.value(), "scopes"));
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientSecret} redacted
     */
    @Override
    public String toString() {
        return "GitHubGetOrCreateAuthorizationForAppPayload[clientSecret=<redacted>, scopes=" + scopes + ", note="
                + note + ", noteUrl=" + noteUrl + ", fingerprint=" + fingerprint + "]";
    }
}
