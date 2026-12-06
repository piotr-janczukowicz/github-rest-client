package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubArtifactDeploymentRecordBuilder {

    private Long id;
    private String digest;
    private String logicalEnvironment;
    private String physicalEnvironment;
    private String cluster;
    private String deploymentName;
    private Map<String, String> tags;
    private List<GitHubArtifactRuntimeRisk> runtimeRisks;
    private Instant createdAt;
    private Instant updatedAt;
    private Long attestationId;

    private GitHubArtifactDeploymentRecordBuilder() {}

    public static GitHubArtifactDeploymentRecordBuilder builder() {
        return new GitHubArtifactDeploymentRecordBuilder();
    }

    public static GitHubArtifactDeploymentRecordBuilder builder(final GitHubArtifactDeploymentRecord from) {
        return new GitHubArtifactDeploymentRecordBuilder()
                .id(from.id())
                .digest(from.digest())
                .logicalEnvironment(from.logicalEnvironment())
                .physicalEnvironment(from.physicalEnvironment())
                .cluster(from.cluster())
                .deploymentName(from.deploymentName())
                .tags(from.tags())
                .runtimeRisks(from.runtimeRisks())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .attestationId(from.attestationId());
    }

    public GitHubArtifactDeploymentRecordBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder logicalEnvironment(final String logicalEnvironment) {
        this.logicalEnvironment = logicalEnvironment;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder physicalEnvironment(final String physicalEnvironment) {
        this.physicalEnvironment = physicalEnvironment;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder cluster(final String cluster) {
        this.cluster = cluster;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder deploymentName(final String deploymentName) {
        this.deploymentName = deploymentName;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder tags(final Map<String, String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder runtimeRisks(final List<GitHubArtifactRuntimeRisk> runtimeRisks) {
        this.runtimeRisks = runtimeRisks;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubArtifactDeploymentRecordBuilder attestationId(final Long attestationId) {
        this.attestationId = attestationId;
        return this;
    }

    public GitHubArtifactDeploymentRecord build() {
        return new GitHubArtifactDeploymentRecord(id, digest, logicalEnvironment, physicalEnvironment, cluster, deploymentName, tags, runtimeRisks, createdAt, updatedAt, attestationId);
    }
}
