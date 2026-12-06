package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsPolicyRepoConditionsBuilder {

    private GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath;

    private GitHubActionsPolicyRepoConditionsBuilder() {}

    public static GitHubActionsPolicyRepoConditionsBuilder builder() {
        return new GitHubActionsPolicyRepoConditionsBuilder();
    }

    public static GitHubActionsPolicyRepoConditionsBuilder builder(final GitHubActionsPolicyRepoConditions from) {
        return new GitHubActionsPolicyRepoConditionsBuilder()
                .workflowPath(from.workflowPath());
    }

    public GitHubActionsPolicyRepoConditionsBuilder workflowPath(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {
        this.workflowPath = workflowPath;
        return this;
    }

    public GitHubActionsPolicyRepoConditions build() {
        return new GitHubActionsPolicyRepoConditions(workflowPath);
    }
}
