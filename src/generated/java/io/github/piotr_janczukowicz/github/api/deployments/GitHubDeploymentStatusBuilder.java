package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubDeploymentStatusBuilder {

    private String url;
    private long id;
    private String nodeId;
    private GitHubDeploymentStatusState state;
    private GitHubSimpleUser creator;
    private String description;
    private String environment;
    private String targetUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private String deploymentUrl;
    private String repositoryUrl;
    private String environmentUrl;
    private String logUrl;
    private GitHubIntegration performedViaGithubApp;

    private GitHubDeploymentStatusBuilder() {}

    public static GitHubDeploymentStatusBuilder builder() {
        return new GitHubDeploymentStatusBuilder();
    }

    public static GitHubDeploymentStatusBuilder builder(final GitHubDeploymentStatus from) {
        return new GitHubDeploymentStatusBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .state(from.state())
                .creator(from.creator())
                .description(from.description())
                .environment(from.environment())
                .targetUrl(from.targetUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .deploymentUrl(from.deploymentUrl())
                .repositoryUrl(from.repositoryUrl())
                .environmentUrl(from.environmentUrl())
                .logUrl(from.logUrl())
                .performedViaGithubApp(from.performedViaGithubApp());
    }

    public GitHubDeploymentStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDeploymentStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDeploymentStatusBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDeploymentStatusBuilder state(final GitHubDeploymentStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubDeploymentStatusBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubDeploymentStatusBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubDeploymentStatusBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubDeploymentStatusBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubDeploymentStatusBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDeploymentStatusBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDeploymentStatusBuilder deploymentUrl(final String deploymentUrl) {
        this.deploymentUrl = deploymentUrl;
        return this;
    }

    public GitHubDeploymentStatusBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubDeploymentStatusBuilder environmentUrl(final String environmentUrl) {
        this.environmentUrl = environmentUrl;
        return this;
    }

    public GitHubDeploymentStatusBuilder logUrl(final String logUrl) {
        this.logUrl = logUrl;
        return this;
    }

    public GitHubDeploymentStatusBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubDeploymentStatus build() {
        return new GitHubDeploymentStatus(url, id, nodeId, state, creator, description, environment, targetUrl, createdAt, updatedAt, deploymentUrl, repositoryUrl, environmentUrl, logUrl, performedViaGithubApp);
    }
}
