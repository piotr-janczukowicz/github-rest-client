package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAuthenticationToken(
        String token,
        Instant expiresAt,

        @Nullable Map<String, Object> permissions,

        @Nullable List<GitHubRepository> repositories,
        @Nullable String singleFile,
        @Nullable GitHubAuthenticationTokenRepositorySelection repositorySelection) {
    public GitHubAuthenticationToken {
        requireNonNull(token, "token");
        requireNonNull(expiresAt, "expiresAt");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitHubAuthenticationToken[token=<redacted>, expiresAt=" + expiresAt + ", permissions=" + permissions
                + ", repositories=" + repositories + ", singleFile=" + singleFile + ", repositorySelection="
                + repositorySelection + "]";
    }
}
