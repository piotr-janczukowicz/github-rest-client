package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactListedDeploymentRecordsBuilder {

    private Integer totalCount;
    private List<GitHubArtifactDeploymentRecord> deploymentRecords;

    private GitHubArtifactListedDeploymentRecordsBuilder() {}

    public static GitHubArtifactListedDeploymentRecordsBuilder builder() {
        return new GitHubArtifactListedDeploymentRecordsBuilder();
    }

    public static GitHubArtifactListedDeploymentRecordsBuilder builder(final GitHubArtifactListedDeploymentRecords from) {
        return new GitHubArtifactListedDeploymentRecordsBuilder()
                .totalCount(from.totalCount())
                .deploymentRecords(from.deploymentRecords());
    }

    public GitHubArtifactListedDeploymentRecordsBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactListedDeploymentRecordsBuilder deploymentRecords(final List<GitHubArtifactDeploymentRecord> deploymentRecords) {
        this.deploymentRecords = deploymentRecords;
        return this;
    }

    public GitHubArtifactListedDeploymentRecords build() {
        return new GitHubArtifactListedDeploymentRecords(totalCount, deploymentRecords);
    }
}
