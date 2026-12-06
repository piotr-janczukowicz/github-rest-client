package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsPolicyWorkflowPathConditionBuilder {

    private GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath;

    private GitHubActionsPolicyWorkflowPathConditionBuilder() {}

    public static GitHubActionsPolicyWorkflowPathConditionBuilder builder() {
        return new GitHubActionsPolicyWorkflowPathConditionBuilder();
    }

    public static GitHubActionsPolicyWorkflowPathConditionBuilder builder(final GitHubActionsPolicyWorkflowPathCondition from) {
        return new GitHubActionsPolicyWorkflowPathConditionBuilder()
                .workflowPath(from.workflowPath());
    }

    public GitHubActionsPolicyWorkflowPathConditionBuilder workflowPath(final GitHubActionsPolicyWorkflowPathConditionWorkflowPath workflowPath) {
        this.workflowPath = workflowPath;
        return this;
    }

    public GitHubActionsPolicyWorkflowPathCondition build() {
        return new GitHubActionsPolicyWorkflowPathCondition(workflowPath);
    }
}
