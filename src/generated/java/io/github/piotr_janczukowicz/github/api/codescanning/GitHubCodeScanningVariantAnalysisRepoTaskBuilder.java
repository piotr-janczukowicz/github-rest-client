package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;

@Generated
public final class GitHubCodeScanningVariantAnalysisRepoTaskBuilder {

    private GitHubSimpleRepository repository;
    private GitHubCodeScanningVariantAnalysisStatus analysisStatus;
    private Long artifactSizeInBytes;
    private Integer resultCount;
    private String failureMessage;
    private String databaseCommitSha;
    private String sourceLocationPrefix;
    private String artifactUrl;

    private GitHubCodeScanningVariantAnalysisRepoTaskBuilder() {}

    public static GitHubCodeScanningVariantAnalysisRepoTaskBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisRepoTaskBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisRepoTaskBuilder builder(final GitHubCodeScanningVariantAnalysisRepoTask from) {
        return new GitHubCodeScanningVariantAnalysisRepoTaskBuilder()
                .repository(from.repository())
                .analysisStatus(from.analysisStatus())
                .artifactSizeInBytes(from.artifactSizeInBytes())
                .resultCount(from.resultCount())
                .failureMessage(from.failureMessage())
                .databaseCommitSha(from.databaseCommitSha())
                .sourceLocationPrefix(from.sourceLocationPrefix())
                .artifactUrl(from.artifactUrl());
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder analysisStatus(final GitHubCodeScanningVariantAnalysisStatus analysisStatus) {
        this.analysisStatus = analysisStatus;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder artifactSizeInBytes(final Long artifactSizeInBytes) {
        this.artifactSizeInBytes = artifactSizeInBytes;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder resultCount(final Integer resultCount) {
        this.resultCount = resultCount;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder failureMessage(final String failureMessage) {
        this.failureMessage = failureMessage;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder databaseCommitSha(final String databaseCommitSha) {
        this.databaseCommitSha = databaseCommitSha;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder sourceLocationPrefix(final String sourceLocationPrefix) {
        this.sourceLocationPrefix = sourceLocationPrefix;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTaskBuilder artifactUrl(final String artifactUrl) {
        this.artifactUrl = artifactUrl;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisRepoTask build() {
        return new GitHubCodeScanningVariantAnalysisRepoTask(repository, analysisStatus, artifactSizeInBytes, resultCount, failureMessage, databaseCommitSha, sourceLocationPrefix, artifactUrl);
    }
}
