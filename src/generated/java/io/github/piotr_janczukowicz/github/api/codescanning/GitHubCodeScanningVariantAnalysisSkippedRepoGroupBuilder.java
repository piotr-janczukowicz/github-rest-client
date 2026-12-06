package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder {

    private int repositoryCount;
    private List<GitHubCodeScanningVariantAnalysisRepository> repositories;

    private GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder() {}

    public static GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder builder(final GitHubCodeScanningVariantAnalysisSkippedRepoGroup from) {
        return new GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder()
                .repositoryCount(from.repositoryCount())
                .repositories(from.repositories());
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder repositoryCount(final int repositoryCount) {
        this.repositoryCount = repositoryCount;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepoGroupBuilder repositories(final List<GitHubCodeScanningVariantAnalysisRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisSkippedRepoGroup build() {
        return new GitHubCodeScanningVariantAnalysisSkippedRepoGroup(repositoryCount, repositories);
    }
}
