package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder {

    private GitHubCodeScanningVariantAnalysisSkippedRepoGroup accessMismatchRepos;
    private GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos notFoundRepos;
    private GitHubCodeScanningVariantAnalysisSkippedRepoGroup noCodeqlDbRepos;
    private GitHubCodeScanningVariantAnalysisSkippedRepoGroup overLimitRepos;

    private GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder() {}

    public static GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder builder(final GitHubCodeScanningVariantAnalysisSkippedRepositories from) {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder()
                .accessMismatchRepos(from.accessMismatchRepos())
                .notFoundRepos(from.notFoundRepos())
                .noCodeqlDbRepos(from.noCodeqlDbRepos())
                .overLimitRepos(from.overLimitRepos());
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder accessMismatchRepos(final GitHubCodeScanningVariantAnalysisSkippedRepoGroup accessMismatchRepos) {
        this.accessMismatchRepos = accessMismatchRepos;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder notFoundRepos(final GitHubCodeScanningVariantAnalysisSkippedRepositoriesNotFoundRepos notFoundRepos) {
        this.notFoundRepos = notFoundRepos;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder noCodeqlDbRepos(final GitHubCodeScanningVariantAnalysisSkippedRepoGroup noCodeqlDbRepos) {
        this.noCodeqlDbRepos = noCodeqlDbRepos;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder overLimitRepos(final GitHubCodeScanningVariantAnalysisSkippedRepoGroup overLimitRepos) {
        this.overLimitRepos = overLimitRepos;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepositories build() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepositories(accessMismatchRepos, notFoundRepos, noCodeqlDbRepos, overLimitRepos);
    }
}
