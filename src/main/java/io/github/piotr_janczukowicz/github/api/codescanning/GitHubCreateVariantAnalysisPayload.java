package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCreateVariantAnalysisPayload(
        GitHubCodeScanningVariantAnalysisLanguage language,
        String queryPack,
        @Nullable List<String> repositories,
        @Nullable List<String> repositoryLists,
        @Nullable List<String> repositoryOwners) {
    public GitHubCreateVariantAnalysisPayload {
        requireNonNull(language, "language");
        requireNonNull(queryPack, "queryPack");
        repositories = ListUtils.copy(repositories);
        repositoryLists = ListUtils.copy(requireSizeAtMost(repositoryLists, 1, "repositoryLists"));
        repositoryOwners = ListUtils.copy(requireSizeAtMost(repositoryOwners, 1, "repositoryOwners"));
        if ((repositories == null && repositoryLists == null && repositoryOwners == null)
                || (repositories != null && repositoryLists != null)
                || (repositories != null && repositoryOwners != null)
                || (repositoryLists != null && repositoryOwners != null)) {
            throw new IllegalArgumentException(
                    "exactly one of repositories, repositoryLists or repositoryOwners is required");
        }
    }
}
