package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleRequiredDeploymentsParametersBuilder {

    private List<String> requiredDeploymentEnvironments;

    private GitHubRepositoryRuleRequiredDeploymentsParametersBuilder() {}

    public static GitHubRepositoryRuleRequiredDeploymentsParametersBuilder builder() {
        return new GitHubRepositoryRuleRequiredDeploymentsParametersBuilder();
    }

    public static GitHubRepositoryRuleRequiredDeploymentsParametersBuilder builder(final GitHubRepositoryRuleRequiredDeploymentsParameters from) {
        return new GitHubRepositoryRuleRequiredDeploymentsParametersBuilder()
                .requiredDeploymentEnvironments(from.requiredDeploymentEnvironments());
    }

    public GitHubRepositoryRuleRequiredDeploymentsParametersBuilder requiredDeploymentEnvironments(final List<String> requiredDeploymentEnvironments) {
        this.requiredDeploymentEnvironments = requiredDeploymentEnvironments;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsParameters build() {
        return new GitHubRepositoryRuleRequiredDeploymentsParameters(requiredDeploymentEnvironments);
    }
}
