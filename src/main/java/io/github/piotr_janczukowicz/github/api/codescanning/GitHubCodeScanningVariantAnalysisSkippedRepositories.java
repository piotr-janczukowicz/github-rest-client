package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCodeScanningVariantAnalysisSkippedRepositories(
        GitHubCodeScanningVariantAnalysisSkippedRepoGroup accessMismatchRepos,
        GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos notFoundRepos,
        GitHubCodeScanningVariantAnalysisSkippedRepoGroup noCodeqlDbRepos,
        GitHubCodeScanningVariantAnalysisSkippedRepoGroup overLimitRepos) {
    public GitHubCodeScanningVariantAnalysisSkippedRepositories {
        requireNonNull(accessMismatchRepos, "accessMismatchRepos");
        requireNonNull(notFoundRepos, "notFoundRepos");
        requireNonNull(noCodeqlDbRepos, "noCodeqlDbRepos");
        requireNonNull(overLimitRepos, "overLimitRepos");
    }
}
