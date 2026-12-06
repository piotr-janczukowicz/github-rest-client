package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetManageUpgradeDownloadStatusFilterBuilder {

    private String uuid;

    private GitHubGetManageUpgradeDownloadStatusFilterBuilder() {}

    public static GitHubGetManageUpgradeDownloadStatusFilterBuilder builder() {
        return new GitHubGetManageUpgradeDownloadStatusFilterBuilder();
    }

    public static GitHubGetManageUpgradeDownloadStatusFilterBuilder builder(final GitHubGetManageUpgradeDownloadStatusFilter from) {
        return new GitHubGetManageUpgradeDownloadStatusFilterBuilder()
                .uuid(from.uuid());
    }

    public GitHubGetManageUpgradeDownloadStatusFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetManageUpgradeDownloadStatusFilter build() {
        return new GitHubGetManageUpgradeDownloadStatusFilter(uuid);
    }
}
