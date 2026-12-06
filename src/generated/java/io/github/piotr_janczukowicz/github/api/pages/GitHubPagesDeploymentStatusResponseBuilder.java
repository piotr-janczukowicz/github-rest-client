package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesDeploymentStatusResponseBuilder {

    private GitHubPagesDeploymentStatus status;

    private GitHubPagesDeploymentStatusResponseBuilder() {}

    public static GitHubPagesDeploymentStatusResponseBuilder builder() {
        return new GitHubPagesDeploymentStatusResponseBuilder();
    }

    public static GitHubPagesDeploymentStatusResponseBuilder builder(final GitHubPagesDeploymentStatusResponse from) {
        return new GitHubPagesDeploymentStatusResponseBuilder()
                .status(from.status());
    }

    public GitHubPagesDeploymentStatusResponseBuilder status(final GitHubPagesDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitHubPagesDeploymentStatusResponse build() {
        return new GitHubPagesDeploymentStatusResponse(status);
    }
}
