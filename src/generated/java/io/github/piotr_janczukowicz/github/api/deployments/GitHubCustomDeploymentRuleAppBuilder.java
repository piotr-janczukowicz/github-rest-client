package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCustomDeploymentRuleAppBuilder {

    private long id;
    private String slug;
    private String integrationUrl;
    private String nodeId;

    private GitHubCustomDeploymentRuleAppBuilder() {}

    public static GitHubCustomDeploymentRuleAppBuilder builder() {
        return new GitHubCustomDeploymentRuleAppBuilder();
    }

    public static GitHubCustomDeploymentRuleAppBuilder builder(final GitHubCustomDeploymentRuleApp from) {
        return new GitHubCustomDeploymentRuleAppBuilder()
                .id(from.id())
                .slug(from.slug())
                .integrationUrl(from.integrationUrl())
                .nodeId(from.nodeId());
    }

    public GitHubCustomDeploymentRuleAppBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCustomDeploymentRuleAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubCustomDeploymentRuleAppBuilder integrationUrl(final String integrationUrl) {
        this.integrationUrl = integrationUrl;
        return this;
    }

    public GitHubCustomDeploymentRuleAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCustomDeploymentRuleApp build() {
        return new GitHubCustomDeploymentRuleApp(id, slug, integrationUrl, nodeId);
    }
}
