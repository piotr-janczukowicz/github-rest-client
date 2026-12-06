package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageUpgradeDownloadStatusOrchestrationBuilder {

    private GitHubManageUpgradeDownloadStatusOrchestrationPhase phase;
    private String errorMessage;
    private Integer maxParallel;
    private Integer queued;
    private Integer inFlight;
    private Integer completed;
    private Integer failed;
    private Integer total;

    private GitHubManageUpgradeDownloadStatusOrchestrationBuilder() {}

    public static GitHubManageUpgradeDownloadStatusOrchestrationBuilder builder() {
        return new GitHubManageUpgradeDownloadStatusOrchestrationBuilder();
    }

    public static GitHubManageUpgradeDownloadStatusOrchestrationBuilder builder(final GitHubManageUpgradeDownloadStatusOrchestration from) {
        return new GitHubManageUpgradeDownloadStatusOrchestrationBuilder()
                .phase(from.phase())
                .errorMessage(from.errorMessage())
                .maxParallel(from.maxParallel())
                .queued(from.queued())
                .inFlight(from.inFlight())
                .completed(from.completed())
                .failed(from.failed())
                .total(from.total());
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder phase(final GitHubManageUpgradeDownloadStatusOrchestrationPhase phase) {
        this.phase = phase;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder maxParallel(final Integer maxParallel) {
        this.maxParallel = maxParallel;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder queued(final Integer queued) {
        this.queued = queued;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder inFlight(final Integer inFlight) {
        this.inFlight = inFlight;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder completed(final Integer completed) {
        this.completed = completed;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder failed(final Integer failed) {
        this.failed = failed;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestrationBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusOrchestration build() {
        return new GitHubManageUpgradeDownloadStatusOrchestration(phase, errorMessage, maxParallel, queued, inFlight, completed, failed, total);
    }
}
