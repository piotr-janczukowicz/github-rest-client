package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleWorkflowsBuilder {

    private GitHubRepositoryRuleWorkflowsType type;
    private GitHubRepositoryRuleWorkflowsParameters parameters;

    private GitHubRepositoryRuleWorkflowsBuilder() {}

    public static GitHubRepositoryRuleWorkflowsBuilder builder() {
        return new GitHubRepositoryRuleWorkflowsBuilder();
    }

    public static GitHubRepositoryRuleWorkflowsBuilder builder(final GitHubRepositoryRuleWorkflows from) {
        return new GitHubRepositoryRuleWorkflowsBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleWorkflowsBuilder type(final GitHubRepositoryRuleWorkflowsType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsBuilder parameters(final GitHubRepositoryRuleWorkflowsParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleWorkflows build() {
        return new GitHubRepositoryRuleWorkflows(type, parameters);
    }
}
