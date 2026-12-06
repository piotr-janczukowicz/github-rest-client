package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubEnvironmentBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private List<GitHubEnvironmentProtectionRule> protectionRules;
    private GitHubDeploymentBranchPolicySettings deploymentBranchPolicy;

    private GitHubEnvironmentBuilder() {}

    public static GitHubEnvironmentBuilder builder() {
        return new GitHubEnvironmentBuilder();
    }

    public static GitHubEnvironmentBuilder builder(final GitHubEnvironment from) {
        return new GitHubEnvironmentBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .protectionRules(from.protectionRules())
                .deploymentBranchPolicy(from.deploymentBranchPolicy());
    }

    public GitHubEnvironmentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnvironmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubEnvironmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnvironmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEnvironmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnvironmentBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnvironmentBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnvironmentBuilder protectionRules(final List<GitHubEnvironmentProtectionRule> protectionRules) {
        this.protectionRules = protectionRules;
        return this;
    }

    public GitHubEnvironmentBuilder deploymentBranchPolicy(final GitHubDeploymentBranchPolicySettings deploymentBranchPolicy) {
        this.deploymentBranchPolicy = deploymentBranchPolicy;
        return this;
    }

    public GitHubEnvironment build() {
        return new GitHubEnvironment(id, nodeId, name, url, htmlUrl, createdAt, updatedAt, protectionRules, deploymentBranchPolicy);
    }
}
