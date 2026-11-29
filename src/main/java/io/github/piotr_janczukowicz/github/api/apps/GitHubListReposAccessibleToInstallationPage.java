package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListReposAccessibleToInstallationPage(
        int totalCount,
        List<GitHubListReposAccessibleToInstallationRepository> repositories,
        @Nullable String repositorySelection) {
    public GitHubListReposAccessibleToInstallationPage {
        requireNonNull(repositories, "repositories");
    }
}
