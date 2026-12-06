package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPendingDeploymentEnvironmentBuilder {

    private Long id;
    private String nodeId;
    private String name;
    private String url;
    private String htmlUrl;

    private GitHubPendingDeploymentEnvironmentBuilder() {}

    public static GitHubPendingDeploymentEnvironmentBuilder builder() {
        return new GitHubPendingDeploymentEnvironmentBuilder();
    }

    public static GitHubPendingDeploymentEnvironmentBuilder builder(final GitHubPendingDeploymentEnvironment from) {
        return new GitHubPendingDeploymentEnvironmentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubPendingDeploymentEnvironmentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPendingDeploymentEnvironmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPendingDeploymentEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPendingDeploymentEnvironmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPendingDeploymentEnvironmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPendingDeploymentEnvironment build() {
        return new GitHubPendingDeploymentEnvironment(id, nodeId, name, url, htmlUrl);
    }
}
