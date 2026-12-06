package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsGetDefaultWorkflowPermissionsBuilder {

    private GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions;
    private boolean canApprovePullRequestReviews;

    private GitHubActionsGetDefaultWorkflowPermissionsBuilder() {}

    public static GitHubActionsGetDefaultWorkflowPermissionsBuilder builder() {
        return new GitHubActionsGetDefaultWorkflowPermissionsBuilder();
    }

    public static GitHubActionsGetDefaultWorkflowPermissionsBuilder builder(final GitHubActionsGetDefaultWorkflowPermissions from) {
        return new GitHubActionsGetDefaultWorkflowPermissionsBuilder()
                .defaultWorkflowPermissions(from.defaultWorkflowPermissions())
                .canApprovePullRequestReviews(from.canApprovePullRequestReviews());
    }

    public GitHubActionsGetDefaultWorkflowPermissionsBuilder defaultWorkflowPermissions(final GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions) {
        this.defaultWorkflowPermissions = defaultWorkflowPermissions;
        return this;
    }

    public GitHubActionsGetDefaultWorkflowPermissionsBuilder canApprovePullRequestReviews(final boolean canApprovePullRequestReviews) {
        this.canApprovePullRequestReviews = canApprovePullRequestReviews;
        return this;
    }

    public GitHubActionsGetDefaultWorkflowPermissions build() {
        return new GitHubActionsGetDefaultWorkflowPermissions(defaultWorkflowPermissions, canApprovePullRequestReviews);
    }
}
