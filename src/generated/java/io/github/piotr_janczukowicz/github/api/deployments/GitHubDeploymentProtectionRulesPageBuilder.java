package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubDeploymentProtectionRulesPageBuilder {

    private Integer totalCount;
    private List<GitHubDeploymentProtectionRule> customDeploymentProtectionRules;

    private GitHubDeploymentProtectionRulesPageBuilder() {}

    public static GitHubDeploymentProtectionRulesPageBuilder builder() {
        return new GitHubDeploymentProtectionRulesPageBuilder();
    }

    public static GitHubDeploymentProtectionRulesPageBuilder builder(final GitHubDeploymentProtectionRulesPage from) {
        return new GitHubDeploymentProtectionRulesPageBuilder()
                .totalCount(from.totalCount())
                .customDeploymentProtectionRules(from.customDeploymentProtectionRules());
    }

    public GitHubDeploymentProtectionRulesPageBuilder totalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubDeploymentProtectionRulesPageBuilder customDeploymentProtectionRules(final List<GitHubDeploymentProtectionRule> customDeploymentProtectionRules) {
        this.customDeploymentProtectionRules = customDeploymentProtectionRules;
        return this;
    }

    public GitHubDeploymentProtectionRulesPage build() {
        return new GitHubDeploymentProtectionRulesPage(totalCount, customDeploymentProtectionRules);
    }
}
