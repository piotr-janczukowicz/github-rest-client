package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactCreatedDeploymentRecordsBuilder {

    private int totalCount;
    private List<GitHubArtifactDeploymentRecord> deploymentRecords;

    private GitHubArtifactCreatedDeploymentRecordsBuilder() {}

    public static GitHubArtifactCreatedDeploymentRecordsBuilder builder() {
        return new GitHubArtifactCreatedDeploymentRecordsBuilder();
    }

    public static GitHubArtifactCreatedDeploymentRecordsBuilder builder(final GitHubArtifactCreatedDeploymentRecords from) {
        return new GitHubArtifactCreatedDeploymentRecordsBuilder()
                .totalCount(from.totalCount())
                .deploymentRecords(from.deploymentRecords());
    }

    public GitHubArtifactCreatedDeploymentRecordsBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactCreatedDeploymentRecordsBuilder deploymentRecords(final List<GitHubArtifactDeploymentRecord> deploymentRecords) {
        this.deploymentRecords = deploymentRecords;
        return this;
    }

    public GitHubArtifactCreatedDeploymentRecords build() {
        return new GitHubArtifactCreatedDeploymentRecords(totalCount, deploymentRecords);
    }
}
