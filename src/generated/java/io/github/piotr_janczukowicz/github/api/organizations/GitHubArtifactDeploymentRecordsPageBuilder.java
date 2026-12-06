package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubArtifactDeploymentRecordsPageBuilder {

    private int totalCount;
    private List<GitHubArtifactDeploymentRecord> deploymentRecords;
    private List<GitHubArtifactDeploymentError> errors;

    private GitHubArtifactDeploymentRecordsPageBuilder() {}

    public static GitHubArtifactDeploymentRecordsPageBuilder builder() {
        return new GitHubArtifactDeploymentRecordsPageBuilder();
    }

    public static GitHubArtifactDeploymentRecordsPageBuilder builder(final GitHubArtifactDeploymentRecordsPage from) {
        return new GitHubArtifactDeploymentRecordsPageBuilder()
                .totalCount(from.totalCount())
                .deploymentRecords(from.deploymentRecords())
                .errors(from.errors());
    }

    public GitHubArtifactDeploymentRecordsPageBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactDeploymentRecordsPageBuilder deploymentRecords(final List<GitHubArtifactDeploymentRecord> deploymentRecords) {
        this.deploymentRecords = deploymentRecords;
        return this;
    }

    public GitHubArtifactDeploymentRecordsPageBuilder errors(final List<GitHubArtifactDeploymentError> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubArtifactDeploymentRecordsPage build() {
        return new GitHubArtifactDeploymentRecordsPage(totalCount, deploymentRecords, errors);
    }
}
