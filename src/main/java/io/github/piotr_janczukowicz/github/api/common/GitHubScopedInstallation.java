package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubScopedInstallation(
        GitHubAppPermissions permissions,
        GitHubScopedInstallationRepositorySelection repositorySelection,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String singleFileName,
        @Nullable Boolean hasMultipleSingleFiles,
        @Nullable List<String> singleFilePaths,
        String repositoriesUrl,
        GitHubSimpleUser account) {
    public GitHubScopedInstallation {
        requireNonNull(permissions, "permissions");
        requireNonNull(repositorySelection, "repositorySelection");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(account, "account");
    }
}
