package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageDownloadUpgradeNodeResultBuilder {

    private String hostname;
    private String uuid;
    private String downloadId;
    private String message;
    private String error;

    private GitHubManageDownloadUpgradeNodeResultBuilder() {}

    public static GitHubManageDownloadUpgradeNodeResultBuilder builder() {
        return new GitHubManageDownloadUpgradeNodeResultBuilder();
    }

    public static GitHubManageDownloadUpgradeNodeResultBuilder builder(final GitHubManageDownloadUpgradeNodeResult from) {
        return new GitHubManageDownloadUpgradeNodeResultBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .downloadId(from.downloadId())
                .message(from.message())
                .error(from.error());
    }

    public GitHubManageDownloadUpgradeNodeResultBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageDownloadUpgradeNodeResultBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageDownloadUpgradeNodeResultBuilder downloadId(final String downloadId) {
        this.downloadId = downloadId;
        return this;
    }

    public GitHubManageDownloadUpgradeNodeResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageDownloadUpgradeNodeResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageDownloadUpgradeNodeResult build() {
        return new GitHubManageDownloadUpgradeNodeResult(hostname, uuid, downloadId, message, error);
    }
}
