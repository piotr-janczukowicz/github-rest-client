package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetManageUpgradeStatusFilterBuilder {

    private String uuid;
    private Boolean isVerbose;

    private GitHubGetManageUpgradeStatusFilterBuilder() {}

    public static GitHubGetManageUpgradeStatusFilterBuilder builder() {
        return new GitHubGetManageUpgradeStatusFilterBuilder();
    }

    public static GitHubGetManageUpgradeStatusFilterBuilder builder(final GitHubGetManageUpgradeStatusFilter from) {
        return new GitHubGetManageUpgradeStatusFilterBuilder()
                .uuid(from.uuid())
                .isVerbose(from.isVerbose());
    }

    public GitHubGetManageUpgradeStatusFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetManageUpgradeStatusFilterBuilder isVerbose(final Boolean isVerbose) {
        this.isVerbose = isVerbose;
        return this;
    }

    public GitHubGetManageUpgradeStatusFilter build() {
        return new GitHubGetManageUpgradeStatusFilter(uuid, isVerbose);
    }
}
