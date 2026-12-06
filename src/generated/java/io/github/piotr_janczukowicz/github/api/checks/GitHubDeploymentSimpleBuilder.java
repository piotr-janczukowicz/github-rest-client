package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import java.time.Instant;

@Generated
public final class GitHubDeploymentSimpleBuilder {

    private String url;
    private long id;
    private String nodeId;
    private String task;
    private String originalEnvironment;
    private String environment;
    private String description;
    private Instant createdAt;
    private Instant updatedAt;
    private String statusesUrl;
    private String repositoryUrl;
    private Boolean transientEnvironment;
    private Boolean productionEnvironment;
    private GitHubIntegration performedViaGithubApp;

    private GitHubDeploymentSimpleBuilder() {}

    public static GitHubDeploymentSimpleBuilder builder() {
        return new GitHubDeploymentSimpleBuilder();
    }

    public static GitHubDeploymentSimpleBuilder builder(final GitHubDeploymentSimple from) {
        return new GitHubDeploymentSimpleBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .task(from.task())
                .originalEnvironment(from.originalEnvironment())
                .environment(from.environment())
                .description(from.description())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .statusesUrl(from.statusesUrl())
                .repositoryUrl(from.repositoryUrl())
                .transientEnvironment(from.transientEnvironment())
                .productionEnvironment(from.productionEnvironment())
                .performedViaGithubApp(from.performedViaGithubApp());
    }

    public GitHubDeploymentSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDeploymentSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDeploymentSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDeploymentSimpleBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubDeploymentSimpleBuilder originalEnvironment(final String originalEnvironment) {
        this.originalEnvironment = originalEnvironment;
        return this;
    }

    public GitHubDeploymentSimpleBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubDeploymentSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubDeploymentSimpleBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDeploymentSimpleBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDeploymentSimpleBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubDeploymentSimpleBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubDeploymentSimpleBuilder transientEnvironment(final Boolean transientEnvironment) {
        this.transientEnvironment = transientEnvironment;
        return this;
    }

    public GitHubDeploymentSimpleBuilder productionEnvironment(final Boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
        return this;
    }

    public GitHubDeploymentSimpleBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubDeploymentSimple build() {
        return new GitHubDeploymentSimple(url, id, nodeId, task, originalEnvironment, environment, description, createdAt, updatedAt, statusesUrl, repositoryUrl, transientEnvironment, productionEnvironment, performedViaGithubApp);
    }
}
