package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageApplyUpgradeResultBuilder {

    private String hostname;
    private String uuid;
    private String message;
    private String error;

    private GitHubManageApplyUpgradeResultBuilder() {}

    public static GitHubManageApplyUpgradeResultBuilder builder() {
        return new GitHubManageApplyUpgradeResultBuilder();
    }

    public static GitHubManageApplyUpgradeResultBuilder builder(final GitHubManageApplyUpgradeResult from) {
        return new GitHubManageApplyUpgradeResultBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .message(from.message())
                .error(from.error());
    }

    public GitHubManageApplyUpgradeResultBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageApplyUpgradeResultBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageApplyUpgradeResultBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubManageApplyUpgradeResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageApplyUpgradeResult build() {
        return new GitHubManageApplyUpgradeResult(hostname, uuid, message, error);
    }
}
