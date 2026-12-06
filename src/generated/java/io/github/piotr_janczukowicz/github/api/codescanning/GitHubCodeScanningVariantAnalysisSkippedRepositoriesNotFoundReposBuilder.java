package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder {

    private int repositoryCount;
    private List<String> repositoryFullNames;

    private GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder() {}

    public static GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder builder(final GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos from) {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder()
                .repositoryCount(from.repositoryCount())
                .repositoryFullNames(from.repositoryFullNames());
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder repositoryCount(final int repositoryCount) {
        this.repositoryCount = repositoryCount;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundReposBuilder repositoryFullNames(final List<String> repositoryFullNames) {
        this.repositoryFullNames = repositoryFullNames;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos build() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos(repositoryCount, repositoryFullNames);
    }
}
