package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateClusterDeploymentRecordsJobPayloadBuilder {

    private String logicalEnvironment;
    private String physicalEnvironment;
    private List<GitHubClusterDeploymentRecordItem> deployments;

    private GitHubCreateClusterDeploymentRecordsJobPayloadBuilder() {}

    public static GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder() {
        return new GitHubCreateClusterDeploymentRecordsJobPayloadBuilder();
    }

    public static GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder(final GitHubCreateClusterDeploymentRecordsJobPayload from) {
        return new GitHubCreateClusterDeploymentRecordsJobPayloadBuilder()
                .logicalEnvironment(from.logicalEnvironment())
                .physicalEnvironment(from.physicalEnvironment())
                .deployments(from.deployments());
    }

    public GitHubCreateClusterDeploymentRecordsJobPayloadBuilder logicalEnvironment(final String logicalEnvironment) {
        this.logicalEnvironment = logicalEnvironment;
        return this;
    }

    public GitHubCreateClusterDeploymentRecordsJobPayloadBuilder physicalEnvironment(final String physicalEnvironment) {
        this.physicalEnvironment = physicalEnvironment;
        return this;
    }

    public GitHubCreateClusterDeploymentRecordsJobPayloadBuilder deployments(final List<GitHubClusterDeploymentRecordItem> deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubCreateClusterDeploymentRecordsJobPayload build() {
        return new GitHubCreateClusterDeploymentRecordsJobPayload(logicalEnvironment, physicalEnvironment, deployments);
    }
}
