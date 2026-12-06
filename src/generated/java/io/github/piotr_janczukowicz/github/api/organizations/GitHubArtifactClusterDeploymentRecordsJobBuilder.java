package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubArtifactClusterDeploymentRecordsJobBuilder {

    private long jobId;
    private List<Map<String, Object>> errors;

    private GitHubArtifactClusterDeploymentRecordsJobBuilder() {}

    public static GitHubArtifactClusterDeploymentRecordsJobBuilder builder() {
        return new GitHubArtifactClusterDeploymentRecordsJobBuilder();
    }

    public static GitHubArtifactClusterDeploymentRecordsJobBuilder builder(final GitHubArtifactClusterDeploymentRecordsJob from) {
        return new GitHubArtifactClusterDeploymentRecordsJobBuilder()
                .jobId(from.jobId())
                .errors(from.errors());
    }

    public GitHubArtifactClusterDeploymentRecordsJobBuilder jobId(final long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobBuilder errors(final List<Map<String, Object>> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJob build() {
        return new GitHubArtifactClusterDeploymentRecordsJob(jobId, errors);
    }
}
