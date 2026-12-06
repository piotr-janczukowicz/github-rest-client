package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubArtifactClusterDeploymentRecordsJobStatusBuilder {

    private long jobId;
    private GitHubArtifactClusterJobStatus status;
    private Instant startedAt;
    private Integer totalCount;
    private List<Map<String, Object>> errors;

    private GitHubArtifactClusterDeploymentRecordsJobStatusBuilder() {}

    public static GitHubArtifactClusterDeploymentRecordsJobStatusBuilder builder() {
        return new GitHubArtifactClusterDeploymentRecordsJobStatusBuilder();
    }

    public static GitHubArtifactClusterDeploymentRecordsJobStatusBuilder builder(final GitHubArtifactClusterDeploymentRecordsJobStatus from) {
        return new GitHubArtifactClusterDeploymentRecordsJobStatusBuilder()
                .jobId(from.jobId())
                .status(from.status())
                .startedAt(from.startedAt())
                .totalCount(from.totalCount())
                .errors(from.errors());
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatusBuilder jobId(final long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatusBuilder status(final GitHubArtifactClusterJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatusBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatusBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatusBuilder errors(final List<Map<String, Object>> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubArtifactClusterDeploymentRecordsJobStatus build() {
        return new GitHubArtifactClusterDeploymentRecordsJobStatus(jobId, status, startedAt, totalCount, errors);
    }
}
