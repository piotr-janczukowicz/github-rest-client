package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageDownloadUpgradePayloadBuilder {

    private String version;
    private Boolean force;
    private List<String> uuids;
    private Integer maxParallel;
    private String nodeTimeout;
    private Integer maxAttempts;

    private GitHubManageDownloadUpgradePayloadBuilder() {}

    public static GitHubManageDownloadUpgradePayloadBuilder builder() {
        return new GitHubManageDownloadUpgradePayloadBuilder();
    }

    public static GitHubManageDownloadUpgradePayloadBuilder builder(final GitHubManageDownloadUpgradePayload from) {
        return new GitHubManageDownloadUpgradePayloadBuilder()
                .version(from.version())
                .force(from.force())
                .uuids(from.uuids())
                .maxParallel(from.maxParallel())
                .nodeTimeout(from.nodeTimeout())
                .maxAttempts(from.maxAttempts());
    }

    public GitHubManageDownloadUpgradePayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubManageDownloadUpgradePayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitHubManageDownloadUpgradePayloadBuilder uuids(final List<String> uuids) {
        this.uuids = uuids;
        return this;
    }

    public GitHubManageDownloadUpgradePayloadBuilder maxParallel(final Integer maxParallel) {
        this.maxParallel = maxParallel;
        return this;
    }

    public GitHubManageDownloadUpgradePayloadBuilder nodeTimeout(final String nodeTimeout) {
        this.nodeTimeout = nodeTimeout;
        return this;
    }

    public GitHubManageDownloadUpgradePayloadBuilder maxAttempts(final Integer maxAttempts) {
        this.maxAttempts = maxAttempts;
        return this;
    }

    public GitHubManageDownloadUpgradePayload build() {
        return new GitHubManageDownloadUpgradePayload(version, force, uuids, maxParallel, nodeTimeout, maxAttempts);
    }
}
