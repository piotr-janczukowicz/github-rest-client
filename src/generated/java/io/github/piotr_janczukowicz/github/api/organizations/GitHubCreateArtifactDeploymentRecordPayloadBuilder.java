package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubCreateArtifactDeploymentRecordPayloadBuilder {

    private String name;
    private String digest;
    private String version;
    private GitHubArtifactDeploymentStatus status;
    private String logicalEnvironment;
    private String physicalEnvironment;
    private String cluster;
    private String deploymentName;
    private Map<String, String> tags;
    private List<GitHubArtifactRuntimeRisk> runtimeRisks;
    private String githubRepository;
    private Boolean returnRecords;

    private GitHubCreateArtifactDeploymentRecordPayloadBuilder() {}

    public static GitHubCreateArtifactDeploymentRecordPayloadBuilder builder() {
        return new GitHubCreateArtifactDeploymentRecordPayloadBuilder();
    }

    public static GitHubCreateArtifactDeploymentRecordPayloadBuilder builder(final GitHubCreateArtifactDeploymentRecordPayload from) {
        return new GitHubCreateArtifactDeploymentRecordPayloadBuilder()
                .name(from.name())
                .digest(from.digest())
                .version(from.version())
                .status(from.status())
                .logicalEnvironment(from.logicalEnvironment())
                .physicalEnvironment(from.physicalEnvironment())
                .cluster(from.cluster())
                .deploymentName(from.deploymentName())
                .tags(from.tags())
                .runtimeRisks(from.runtimeRisks())
                .githubRepository(from.githubRepository())
                .returnRecords(from.returnRecords());
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder status(final GitHubArtifactDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder logicalEnvironment(final String logicalEnvironment) {
        this.logicalEnvironment = logicalEnvironment;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder physicalEnvironment(final String physicalEnvironment) {
        this.physicalEnvironment = physicalEnvironment;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder cluster(final String cluster) {
        this.cluster = cluster;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder deploymentName(final String deploymentName) {
        this.deploymentName = deploymentName;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder tags(final Map<String, String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder runtimeRisks(final List<GitHubArtifactRuntimeRisk> runtimeRisks) {
        this.runtimeRisks = runtimeRisks;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder githubRepository(final String githubRepository) {
        this.githubRepository = githubRepository;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayloadBuilder returnRecords(final Boolean returnRecords) {
        this.returnRecords = returnRecords;
        return this;
    }

    public GitHubCreateArtifactDeploymentRecordPayload build() {
        return new GitHubCreateArtifactDeploymentRecordPayload(name, digest, version, status, logicalEnvironment, physicalEnvironment, cluster, deploymentName, tags, runtimeRisks, githubRepository, returnRecords);
    }
}
