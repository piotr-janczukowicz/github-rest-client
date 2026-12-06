package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCustomDeploymentRuleIntegrationsPageBuilder {

    private Integer totalCount;
    private List<GitHubCustomDeploymentRuleApp> availableCustomDeploymentProtectionRuleIntegrations;

    private GitHubCustomDeploymentRuleIntegrationsPageBuilder() {}

    public static GitHubCustomDeploymentRuleIntegrationsPageBuilder builder() {
        return new GitHubCustomDeploymentRuleIntegrationsPageBuilder();
    }

    public static GitHubCustomDeploymentRuleIntegrationsPageBuilder builder(final GitHubCustomDeploymentRuleIntegrationsPage from) {
        return new GitHubCustomDeploymentRuleIntegrationsPageBuilder()
                .totalCount(from.totalCount())
                .availableCustomDeploymentProtectionRuleIntegrations(from.availableCustomDeploymentProtectionRuleIntegrations());
    }

    public GitHubCustomDeploymentRuleIntegrationsPageBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCustomDeploymentRuleIntegrationsPageBuilder availableCustomDeploymentProtectionRuleIntegrations(final List<GitHubCustomDeploymentRuleApp> availableCustomDeploymentProtectionRuleIntegrations) {
        this.availableCustomDeploymentProtectionRuleIntegrations = availableCustomDeploymentProtectionRuleIntegrations;
        return this;
    }

    public GitHubCustomDeploymentRuleIntegrationsPage build() {
        return new GitHubCustomDeploymentRuleIntegrationsPage(totalCount, availableCustomDeploymentProtectionRuleIntegrations);
    }
}
