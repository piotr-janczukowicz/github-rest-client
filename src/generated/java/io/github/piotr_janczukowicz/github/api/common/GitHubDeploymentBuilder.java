package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDeploymentBuilder {

    private String url;
    private long id;
    private String nodeId;
    private String sha;
    private String ref;
    private String task;
    private GitHubDeploymentPayloadValue payload;
    private String originalEnvironment;
    private String environment;
    private String description;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private String statusesUrl;
    private String repositoryUrl;
    private Boolean transientEnvironment;
    private Boolean productionEnvironment;
    private GitHubIntegration performedViaGithubApp;

    private GitHubDeploymentBuilder() {}

    public static GitHubDeploymentBuilder builder() {
        return new GitHubDeploymentBuilder();
    }

    public static GitHubDeploymentBuilder builder(final GitHubDeployment from) {
        return new GitHubDeploymentBuilder()
                .url(from.url())
                .id(from.id())
                .nodeId(from.nodeId())
                .sha(from.sha())
                .ref(from.ref())
                .task(from.task())
                .payload(from.payload())
                .originalEnvironment(from.originalEnvironment())
                .environment(from.environment())
                .description(from.description())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .statusesUrl(from.statusesUrl())
                .repositoryUrl(from.repositoryUrl())
                .transientEnvironment(from.transientEnvironment())
                .productionEnvironment(from.productionEnvironment())
                .performedViaGithubApp(from.performedViaGithubApp());
    }

    public GitHubDeploymentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDeploymentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDeploymentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDeploymentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubDeploymentBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubDeploymentBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubDeploymentBuilder payload(final GitHubDeploymentPayloadValue payload) {
        this.payload = payload;
        return this;
    }

    public GitHubDeploymentBuilder originalEnvironment(final String originalEnvironment) {
        this.originalEnvironment = originalEnvironment;
        return this;
    }

    public GitHubDeploymentBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubDeploymentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubDeploymentBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubDeploymentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDeploymentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDeploymentBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubDeploymentBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubDeploymentBuilder transientEnvironment(final Boolean transientEnvironment) {
        this.transientEnvironment = transientEnvironment;
        return this;
    }

    public GitHubDeploymentBuilder productionEnvironment(final Boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
        return this;
    }

    public GitHubDeploymentBuilder performedViaGithubApp(final GitHubIntegration performedViaGithubApp) {
        this.performedViaGithubApp = performedViaGithubApp;
        return this;
    }

    public GitHubDeployment build() {
        return new GitHubDeployment(url, id, nodeId, sha, ref, task, payload, originalEnvironment, environment, description, creator, createdAt, updatedAt, statusesUrl, repositoryUrl, transientEnvironment, productionEnvironment, performedViaGithubApp);
    }
}
