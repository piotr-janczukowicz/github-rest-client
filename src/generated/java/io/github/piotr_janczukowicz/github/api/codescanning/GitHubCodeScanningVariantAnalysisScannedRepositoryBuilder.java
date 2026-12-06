package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder {

    private GitHubCodeScanningVariantAnalysisRepository repository;
    private GitHubCodeScanningVariantAnalysisStatus analysisStatus;
    private Integer resultCount;
    private Long artifactSizeInBytes;
    private String failureMessage;

    private GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder() {}

    public static GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder builder(final GitHubCodeScanningVariantAnalysisScannedRepository from) {
        return new GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder()
                .repository(from.repository())
                .analysisStatus(from.analysisStatus())
                .resultCount(from.resultCount())
                .artifactSizeInBytes(from.artifactSizeInBytes())
                .failureMessage(from.failureMessage());
    }

    public GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder repository(final GitHubCodeScanningVariantAnalysisRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder analysisStatus(final GitHubCodeScanningVariantAnalysisStatus analysisStatus) {
        this.analysisStatus = analysisStatus;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder resultCount(final Integer resultCount) {
        this.resultCount = resultCount;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder artifactSizeInBytes(final Long artifactSizeInBytes) {
        this.artifactSizeInBytes = artifactSizeInBytes;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisScannedRepositoryBuilder failureMessage(final String failureMessage) {
        this.failureMessage = failureMessage;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisScannedRepository build() {
        return new GitHubCodeScanningVariantAnalysisScannedRepository(repository, analysisStatus, resultCount, artifactSizeInBytes, failureMessage);
    }
}
