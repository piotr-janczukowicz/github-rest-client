package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeploymentProtectionRuleBuilder {

    private long id;
    private String nodeId;
    private boolean enabled;
    private GitHubCustomDeploymentRuleApp app;

    private GitHubDeploymentProtectionRuleBuilder() {}

    public static GitHubDeploymentProtectionRuleBuilder builder() {
        return new GitHubDeploymentProtectionRuleBuilder();
    }

    public static GitHubDeploymentProtectionRuleBuilder builder(final GitHubDeploymentProtectionRule from) {
        return new GitHubDeploymentProtectionRuleBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .enabled(from.enabled())
                .app(from.app());
    }

    public GitHubDeploymentProtectionRuleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDeploymentProtectionRuleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDeploymentProtectionRuleBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubDeploymentProtectionRuleBuilder app(final GitHubCustomDeploymentRuleApp app) {
        this.app = app;
        return this;
    }

    public GitHubDeploymentProtectionRule build() {
        return new GitHubDeploymentProtectionRule(id, nodeId, enabled, app);
    }
}
