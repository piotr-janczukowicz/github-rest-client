package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateSshSigningKeyPayload(@Nullable String title, String key) {
    public GitHubCreateSshSigningKeyPayload {
        requireNonNull(key, "key");
        requireMatches(key, GitHubSchemaPatterns.SSH_SIGNING_KEY, "key");
    }
}
