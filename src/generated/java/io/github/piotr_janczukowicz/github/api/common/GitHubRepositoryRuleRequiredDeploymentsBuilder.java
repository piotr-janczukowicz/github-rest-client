package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleRequiredDeploymentsBuilder {

    private GitHubRepositoryRuleRequiredDeploymentsType type;
    private GitHubRepositoryRuleRequiredDeploymentsParameters parameters;

    private GitHubRepositoryRuleRequiredDeploymentsBuilder() {}

    public static GitHubRepositoryRuleRequiredDeploymentsBuilder builder() {
        return new GitHubRepositoryRuleRequiredDeploymentsBuilder();
    }

    public static GitHubRepositoryRuleRequiredDeploymentsBuilder builder(final GitHubRepositoryRuleRequiredDeployments from) {
        return new GitHubRepositoryRuleRequiredDeploymentsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleRequiredDeploymentsBuilder type(final GitHubRepositoryRuleRequiredDeploymentsType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeploymentsBuilder parameters(final GitHubRepositoryRuleRequiredDeploymentsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleRequiredDeployments build() {
        return new GitHubRepositoryRuleRequiredDeployments(type, parameters);
    }
}
