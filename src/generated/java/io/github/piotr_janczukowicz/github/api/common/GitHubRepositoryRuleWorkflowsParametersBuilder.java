package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleWorkflowsParametersBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubRepositoryRuleParamsWorkflowFileReference> workflows;

    private GitHubRepositoryRuleWorkflowsParametersBuilder() {}

    public static GitHubRepositoryRuleWorkflowsParametersBuilder builder() {
        return new GitHubRepositoryRuleWorkflowsParametersBuilder();
    }

    public static GitHubRepositoryRuleWorkflowsParametersBuilder builder(final GitHubRepositoryRuleWorkflowsParameters from) {
        return new GitHubRepositoryRuleWorkflowsParametersBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .workflows(from.workflows());
    }

    public GitHubRepositoryRuleWorkflowsParametersBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsParametersBuilder workflows(final List<GitHubRepositoryRuleParamsWorkflowFileReference> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubRepositoryRuleWorkflowsParameters build() {
        return new GitHubRepositoryRuleWorkflowsParameters(doNotEnforceOnCreate, workflows);
    }
}
