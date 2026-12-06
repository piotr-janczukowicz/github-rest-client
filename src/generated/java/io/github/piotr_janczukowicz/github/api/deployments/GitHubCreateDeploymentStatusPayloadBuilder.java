package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDeploymentStatusPayloadBuilder {

    private GitHubDeploymentStatusState state;
    private String targetUrl;
    private String logUrl;
    private String description;
    private String environment;
    private String environmentUrl;
    private Boolean autoInactive;

    private GitHubCreateDeploymentStatusPayloadBuilder() {}

    public static GitHubCreateDeploymentStatusPayloadBuilder builder() {
        return new GitHubCreateDeploymentStatusPayloadBuilder();
    }

    public static GitHubCreateDeploymentStatusPayloadBuilder builder(final GitHubCreateDeploymentStatusPayload from) {
        return new GitHubCreateDeploymentStatusPayloadBuilder()
                .state(from.state())
                .targetUrl(from.targetUrl())
                .logUrl(from.logUrl())
                .description(from.description())
                .environment(from.environment())
                .environmentUrl(from.environmentUrl())
                .autoInactive(from.autoInactive());
    }

    public GitHubCreateDeploymentStatusPayloadBuilder state(final GitHubDeploymentStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder logUrl(final String logUrl) {
        this.logUrl = logUrl;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder environmentUrl(final String environmentUrl) {
        this.environmentUrl = environmentUrl;
        return this;
    }

    public GitHubCreateDeploymentStatusPayloadBuilder autoInactive(final Boolean autoInactive) {
        this.autoInactive = autoInactive;
        return this;
    }

    public GitHubCreateDeploymentStatusPayload build() {
        return new GitHubCreateDeploymentStatusPayload(state, targetUrl, logUrl, description, environment, environmentUrl, autoInactive);
    }
}
