package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubInstallationToken(
        String token,

        Instant expiresAt,

        @Nullable GitHubAppPermissions permissions,
        @Nullable GitHubInstallationTokenRepositorySelection repositorySelection,
        @Nullable List<GitHubRepository> repositories,
        @Nullable String singleFile,
        @Nullable Boolean hasMultipleSingleFiles,
        @Nullable List<String> singleFilePaths) {
    public GitHubInstallationToken {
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
        return "GitHubInstallationToken[token=<redacted>, expiresAt=" + expiresAt + ", permissions=" + permissions
                + ", repositorySelection=" + repositorySelection + ", repositories=" + repositories + ", singleFile="
                + singleFile + ", hasMultipleSingleFiles=" + hasMultipleSingleFiles + ", singleFilePaths="
                + singleFilePaths + "]";
    }
}
