package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeleteAuthorizationPayload(String accessToken) {
    public GitHubDeleteAuthorizationPayload {
        requireNonNull(accessToken, "accessToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubDeleteAuthorizationPayload[accessToken=<redacted>]";
    }
}
