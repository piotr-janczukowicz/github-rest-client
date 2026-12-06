package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubClusterDeploymentRecordItemBuilder {

    private String name;
    private String digest;
    private String version;
    private GitHubArtifactDeploymentStatus status;
    private String deploymentName;
    private String githubRepository;
    private Map<String, String> tags;
    private List<GitHubArtifactRuntimeRisk> runtimeRisks;

    private GitHubClusterDeploymentRecordItemBuilder() {}

    public static GitHubClusterDeploymentRecordItemBuilder builder() {
        return new GitHubClusterDeploymentRecordItemBuilder();
    }

    public static GitHubClusterDeploymentRecordItemBuilder builder(final GitHubClusterDeploymentRecordItem from) {
        return new GitHubClusterDeploymentRecordItemBuilder()
                .name(from.name())
                .digest(from.digest())
                .version(from.version())
                .status(from.status())
                .deploymentName(from.deploymentName())
                .githubRepository(from.githubRepository())
                .tags(from.tags())
                .runtimeRisks(from.runtimeRisks());
    }

    public GitHubClusterDeploymentRecordItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder status(final GitHubArtifactDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder deploymentName(final String deploymentName) {
        this.deploymentName = deploymentName;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder githubRepository(final String githubRepository) {
        this.githubRepository = githubRepository;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder tags(final Map<String, String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubClusterDeploymentRecordItemBuilder runtimeRisks(final List<GitHubArtifactRuntimeRisk> runtimeRisks) {
        this.runtimeRisks = runtimeRisks;
        return this;
    }

    public GitHubClusterDeploymentRecordItem build() {
        return new GitHubClusterDeploymentRecordItem(name, digest, version, status, deploymentName, githubRepository, tags, runtimeRisks);
    }
}
