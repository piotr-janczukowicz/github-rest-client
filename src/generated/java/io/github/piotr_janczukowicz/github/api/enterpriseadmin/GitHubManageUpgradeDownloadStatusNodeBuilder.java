package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageUpgradeDownloadStatusNodeBuilder {

    private String hostname;
    private String uuid;
    private String downloadId;
    private String packageName;
    private GitHubManageUpgradeDownloadStatusNodeStatus status;
    private String progress;
    private String error;

    private GitHubManageUpgradeDownloadStatusNodeBuilder() {}

    public static GitHubManageUpgradeDownloadStatusNodeBuilder builder() {
        return new GitHubManageUpgradeDownloadStatusNodeBuilder();
    }

    public static GitHubManageUpgradeDownloadStatusNodeBuilder builder(final GitHubManageUpgradeDownloadStatusNode from) {
        return new GitHubManageUpgradeDownloadStatusNodeBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .downloadId(from.downloadId())
                .packageName(from.packageName())
                .status(from.status())
                .progress(from.progress())
                .error(from.error());
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder downloadId(final String downloadId) {
        this.downloadId = downloadId;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder packageName(final String packageName) {
        this.packageName = packageName;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder status(final GitHubManageUpgradeDownloadStatusNodeStatus status) {
        this.status = status;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder progress(final String progress) {
        this.progress = progress;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNodeBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageUpgradeDownloadStatusNode build() {
        return new GitHubManageUpgradeDownloadStatusNode(hostname, uuid, downloadId, packageName, status, progress, error);
    }
}
