package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningVariantAnalysisBuilder {

    private long id;
    private GitHubSimpleRepository controllerRepo;
    private GitHubSimpleUser actor;
    private GitHubCodeScanningVariantAnalysisLanguage queryLanguage;
    private String queryPackUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant completedAt;
    private GitHubCodeScanningVariantAnalysisOverallStatus status;
    private Long actionsWorkflowRunId;
    private GitHubCodeScanningVariantAnalysisFailureReason failureReason;
    private List<GitHubCodeScanningVariantAnalysisScannedRepository> scannedRepositories;
    private GitHubCodeScanningVariantAnalysisSkippedRepositories skippedRepositories;

    private GitHubCodeScanningVariantAnalysisBuilder() {}

    public static GitHubCodeScanningVariantAnalysisBuilder builder() {
        return new GitHubCodeScanningVariantAnalysisBuilder();
    }

    public static GitHubCodeScanningVariantAnalysisBuilder builder(final GitHubCodeScanningVariantAnalysis from) {
        return new GitHubCodeScanningVariantAnalysisBuilder()
                .id(from.id())
                .controllerRepo(from.controllerRepo())
                .actor(from.actor())
                .queryLanguage(from.queryLanguage())
                .queryPackUrl(from.queryPackUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .completedAt(from.completedAt())
                .status(from.status())
                .actionsWorkflowRunId(from.actionsWorkflowRunId())
                .failureReason(from.failureReason())
                .scannedRepositories(from.scannedRepositories())
                .skippedRepositories(from.skippedRepositories());
    }

    public GitHubCodeScanningVariantAnalysisBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder controllerRepo(final GitHubSimpleRepository controllerRepo) {
        this.controllerRepo = controllerRepo;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder actor(final GitHubSimpleUser actor) {
        this.actor = actor;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder queryLanguage(final GitHubCodeScanningVariantAnalysisLanguage queryLanguage) {
        this.queryLanguage = queryLanguage;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder queryPackUrl(final String queryPackUrl) {
        this.queryPackUrl = queryPackUrl;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder status(final GitHubCodeScanningVariantAnalysisOverallStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder actionsWorkflowRunId(final Long actionsWorkflowRunId) {
        this.actionsWorkflowRunId = actionsWorkflowRunId;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder failureReason(final GitHubCodeScanningVariantAnalysisFailureReason failureReason) {
        this.failureReason = failureReason;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder scannedRepositories(final List<GitHubCodeScanningVariantAnalysisScannedRepository> scannedRepositories) {
        this.scannedRepositories = scannedRepositories;
        return this;
    }

    public GitHubCodeScanningVariantAnalysisBuilder skippedRepositories(final GitHubCodeScanningVariantAnalysisSkippedRepositories skippedRepositories) {
        this.skippedRepositories = skippedRepositories;
        return this;
    }

    public GitHubCodeScanningVariantAnalysis build() {
        return new GitHubCodeScanningVariantAnalysis(id, controllerRepo, actor, queryLanguage, queryPackUrl, createdAt, updatedAt, completedAt, status, actionsWorkflowRunId, failureReason, scannedRepositories, skippedRepositories);
    }
}
