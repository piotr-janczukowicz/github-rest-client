package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePagesDeploymentPayloadBuilder {

    private Long artifactId;
    private String artifactUrl;
    private String environment;
    private String pagesBuildVersion;
    private String oidcToken;

    private GitHubCreatePagesDeploymentPayloadBuilder() {}

    public static GitHubCreatePagesDeploymentPayloadBuilder builder() {
        return new GitHubCreatePagesDeploymentPayloadBuilder();
    }

    public static GitHubCreatePagesDeploymentPayloadBuilder builder(final GitHubCreatePagesDeploymentPayload from) {
        return new GitHubCreatePagesDeploymentPayloadBuilder()
                .artifactId(from.artifactId())
                .artifactUrl(from.artifactUrl())
                .environment(from.environment())
                .pagesBuildVersion(from.pagesBuildVersion())
                .oidcToken(from.oidcToken());
    }

    public GitHubCreatePagesDeploymentPayloadBuilder artifactId(final Long artifactId) {
        this.artifactId = artifactId;
        return this;
    }

    public GitHubCreatePagesDeploymentPayloadBuilder artifactUrl(final String artifactUrl) {
        this.artifactUrl = artifactUrl;
        return this;
    }

    public GitHubCreatePagesDeploymentPayloadBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreatePagesDeploymentPayloadBuilder pagesBuildVersion(final String pagesBuildVersion) {
        this.pagesBuildVersion = pagesBuildVersion;
        return this;
    }

    public GitHubCreatePagesDeploymentPayloadBuilder oidcToken(final String oidcToken) {
        this.oidcToken = oidcToken;
        return this;
    }

    public GitHubCreatePagesDeploymentPayload build() {
        return new GitHubCreatePagesDeploymentPayload(artifactId, artifactUrl, environment, pagesBuildVersion, oidcToken);
    }
}
