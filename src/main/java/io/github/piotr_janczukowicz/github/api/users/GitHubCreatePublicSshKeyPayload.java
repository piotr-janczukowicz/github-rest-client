package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreatePublicSshKeyPayload(@Nullable String title, String key) {
    public GitHubCreatePublicSshKeyPayload {
        requireNonNull(key, "key");
        requireMatches(key, GitHubSchemaPatterns.SSH_PUBLIC_KEY, "key");
    }
}
