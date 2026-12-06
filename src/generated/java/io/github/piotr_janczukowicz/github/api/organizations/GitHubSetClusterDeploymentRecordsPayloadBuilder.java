package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetClusterDeploymentRecordsPayloadBuilder {

    private String logicalEnvironment;
    private String physicalEnvironment;
    private List<GitHubClusterDeploymentRecordItem> deployments;
    private Boolean partialSuccess;
    private Boolean returnRecords;

    private GitHubSetClusterDeploymentRecordsPayloadBuilder() {}

    public static GitHubSetClusterDeploymentRecordsPayloadBuilder builder() {
        return new GitHubSetClusterDeploymentRecordsPayloadBuilder();
    }

    public static GitHubSetClusterDeploymentRecordsPayloadBuilder builder(final GitHubSetClusterDeploymentRecordsPayload from) {
        return new GitHubSetClusterDeploymentRecordsPayloadBuilder()
                .logicalEnvironment(from.logicalEnvironment())
                .physicalEnvironment(from.physicalEnvironment())
                .deployments(from.deployments())
                .partialSuccess(from.partialSuccess())
                .returnRecords(from.returnRecords());
    }

    public GitHubSetClusterDeploymentRecordsPayloadBuilder logicalEnvironment(final String logicalEnvironment) {
        this.logicalEnvironment = logicalEnvironment;
        return this;
    }

    public GitHubSetClusterDeploymentRecordsPayloadBuilder physicalEnvironment(final String physicalEnvironment) {
        this.physicalEnvironment = physicalEnvironment;
        return this;
    }

    public GitHubSetClusterDeploymentRecordsPayloadBuilder deployments(final List<GitHubClusterDeploymentRecordItem> deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubSetClusterDeploymentRecordsPayloadBuilder partialSuccess(final Boolean partialSuccess) {
        this.partialSuccess = partialSuccess;
        return this;
    }

    public GitHubSetClusterDeploymentRecordsPayloadBuilder returnRecords(final Boolean returnRecords) {
        this.returnRecords = returnRecords;
        return this;
    }

    public GitHubSetClusterDeploymentRecordsPayload build() {
        return new GitHubSetClusterDeploymentRecordsPayload(logicalEnvironment, physicalEnvironment, deployments, partialSuccess, returnRecords);
    }
}
