package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubArtifactDeploymentErrorBuilder {

    private GitHubArtifactDeploymentErrorCause cause;
    private GitHubArtifactDeploymentErrorDeployment deployment;

    private GitHubArtifactDeploymentErrorBuilder() {}

    public static GitHubArtifactDeploymentErrorBuilder builder() {
        return new GitHubArtifactDeploymentErrorBuilder();
    }

    public static GitHubArtifactDeploymentErrorBuilder builder(final GitHubArtifactDeploymentError from) {
        return new GitHubArtifactDeploymentErrorBuilder()
                .cause(from.cause())
                .deployment(from.deployment());
    }

    public GitHubArtifactDeploymentErrorBuilder cause(final GitHubArtifactDeploymentErrorCause cause) {
        this.cause = cause;
        return this;
    }

    public GitHubArtifactDeploymentErrorBuilder deployment(final GitHubArtifactDeploymentErrorDeployment deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubArtifactDeploymentError build() {
        return new GitHubArtifactDeploymentError(cause, deployment);
    }
}
