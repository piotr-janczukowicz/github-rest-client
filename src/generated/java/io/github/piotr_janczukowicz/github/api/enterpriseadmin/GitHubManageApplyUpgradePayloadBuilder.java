package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageApplyUpgradePayloadBuilder {

    private String upgradePackageFile;
    private String version;
    private String targetPartition;
    private GitHubManageApplyUpgradePayloadPhase phase;
    private Boolean skipReboot;
    private String uuid;

    private GitHubManageApplyUpgradePayloadBuilder() {}

    public static GitHubManageApplyUpgradePayloadBuilder builder() {
        return new GitHubManageApplyUpgradePayloadBuilder();
    }

    public static GitHubManageApplyUpgradePayloadBuilder builder(final GitHubManageApplyUpgradePayload from) {
        return new GitHubManageApplyUpgradePayloadBuilder()
                .upgradePackageFile(from.upgradePackageFile())
                .version(from.version())
                .targetPartition(from.targetPartition())
                .phase(from.phase())
                .skipReboot(from.skipReboot())
                .uuid(from.uuid());
    }

    public GitHubManageApplyUpgradePayloadBuilder upgradePackageFile(final String upgradePackageFile) {
        this.upgradePackageFile = upgradePackageFile;
        return this;
    }

    public GitHubManageApplyUpgradePayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubManageApplyUpgradePayloadBuilder targetPartition(final String targetPartition) {
        this.targetPartition = targetPartition;
        return this;
    }

    public GitHubManageApplyUpgradePayloadBuilder phase(final GitHubManageApplyUpgradePayloadPhase phase) {
        this.phase = phase;
        return this;
    }

    public GitHubManageApplyUpgradePayloadBuilder skipReboot(final Boolean skipReboot) {
        this.skipReboot = skipReboot;
        return this;
    }

    public GitHubManageApplyUpgradePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageApplyUpgradePayload build() {
        return new GitHubManageApplyUpgradePayload(upgradePackageFile, version, targetPartition, phase, skipReboot, uuid);
    }
}
