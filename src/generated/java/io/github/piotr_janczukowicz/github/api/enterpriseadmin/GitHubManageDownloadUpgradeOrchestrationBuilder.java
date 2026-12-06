package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageDownloadUpgradeOrchestrationBuilder {

    private String message;
    private String downloadId;
    private int maxParallel;
    private int totalNodes;

    private GitHubManageDownloadUpgradeOrchestrationBuilder() {}

    public static GitHubManageDownloadUpgradeOrchestrationBuilder builder() {
        return new GitHubManageDownloadUpgradeOrchestrationBuilder();
    }

    public static GitHubManageDownloadUpgradeOrchestrationBuilder builder(final GitHubManageDownloadUpgradeOrchestration from) {
        return new GitHubManageDownloadUpgradeOrchestrationBuilder()
                .message(from.message())
                .downloadId(from.downloadId())
                .maxParallel(from.maxParallel())
                .totalNodes(from.totalNodes());
    }

    public GitHubManageDownloadUpgradeOrchestrationBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageDownloadUpgradeOrchestrationBuilder downloadId(final String downloadId) {
        this.downloadId = downloadId;
        return this;
    }

    public GitHubManageDownloadUpgradeOrchestrationBuilder maxParallel(final int maxParallel) {
        this.maxParallel = maxParallel;
        return this;
    }

    public GitHubManageDownloadUpgradeOrchestrationBuilder totalNodes(final int totalNodes) {
        this.totalNodes = totalNodes;
        return this;
    }

    public GitHubManageDownloadUpgradeOrchestration build() {
        return new GitHubManageDownloadUpgradeOrchestration(message, downloadId, maxParallel, totalNodes);
    }
}
