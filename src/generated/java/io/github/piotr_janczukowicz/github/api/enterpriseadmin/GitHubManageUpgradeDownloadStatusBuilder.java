package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageUpgradeDownloadStatusBuilder {

    private String downloadId;
    private String packageName;
    private GitHubManageUpgradeDownloadStatusStatus status;
    private String errorMessage;
    private List<GitHubManageUpgradeDownloadStatusNode> nodes;
    private GitHubManageUpgradeDownloadStatusOrchestration orchestration;

    private GitHubManageUpgradeDownloadStatusBuilder() {}

    public static GitHubManageUpgradeDownloadStatusBuilder builder() {
        return new GitHubManageUpgradeDownloadStatusBuilder();
    }

    public static GitHubManageUpgradeDownloadStatusBuilder builder(final GitHubManageUpgradeDownloadStatus from) {
        return new GitHubManageUpgradeDownloadStatusBuilder()
                .downloadId(from.downloadId())
                .packageName(from.packageName())
                .status(from.status())
                .errorMessage(from.errorMessage())
                .nodes(from.nodes())
                .orchestration(from.orchestration());
    }

    public GitHubManageUpgradeDownloadStatusBuilder downloadId(final String downloadId) {
        this.downloadId = downloadId;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusBuilder status(final GitHubManageUpgradeDownloadStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusBuilder nodes(final List<GitHubManageUpgradeDownloadStatusNode> nodes) {
        this.nodes = nodes;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusBuilder orchestration(final GitHubManageUpgradeDownloadStatusOrchestration orchestration) {
        this.orchestration = orchestration;
        return this;
    }

    public GitHubManageUpgradeDownloadStatus build() {
        return new GitHubManageUpgradeDownloadStatus(downloadId, packageName, status, errorMessage, nodes, orchestration);
    }
}
