package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubArtifactDeploymentErrorDeploymentBuilder {

    private String name;
    private String digest;
    private String deploymentName;
    private String version;
    private String status;
    private String githubRepository;
    private Map<String, String> tags;
    private List<String> runtimeRisks;

    private GitHubArtifactDeploymentErrorDeploymentBuilder() {}

    public static GitHubArtifactDeploymentErrorDeploymentBuilder builder() {
        return new GitHubArtifactDeploymentErrorDeploymentBuilder();
    }

    public static GitHubArtifactDeploymentErrorDeploymentBuilder builder(final GitHubArtifactDeploymentErrorDeployment from) {
        return new GitHubArtifactDeploymentErrorDeploymentBuilder()
                .name(from.name())
                .digest(from.digest())
                .deploymentName(from.deploymentName())
                .version(from.version())
                .status(from.status())
                .githubRepository(from.githubRepository())
                .tags(from.tags())
                .runtimeRisks(from.runtimeRisks());
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder digest(final String digest) {
        this.digest = digest;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder deploymentName(final String deploymentName) {
        this.deploymentName = deploymentName;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder githubRepository(final String githubRepository) {
        this.githubRepository = githubRepository;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder tags(final Map<String, String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeploymentBuilder runtimeRisks(final List<String> runtimeRisks) {
        this.runtimeRisks = runtimeRisks;
        return this;
    }

    public GitHubArtifactDeploymentErrorDeployment build() {
        return new GitHubArtifactDeploymentErrorDeployment(name, digest, deploymentName, version, status, githubRepository, tags, runtimeRisks);
    }
}
