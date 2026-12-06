package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsSetDefaultWorkflowPermissionsBuilder {

    private GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions;
    private Boolean canApprovePullRequestReviews;

    private GitHubActionsSetDefaultWorkflowPermissionsBuilder() {}

    public static GitHubActionsSetDefaultWorkflowPermissionsBuilder builder() {
        return new GitHubActionsSetDefaultWorkflowPermissionsBuilder();
    }

    public static GitHubActionsSetDefaultWorkflowPermissionsBuilder builder(final GitHubActionsSetDefaultWorkflowPermissions from) {
        return new GitHubActionsSetDefaultWorkflowPermissionsBuilder()
                .defaultWorkflowPermissions(from.defaultWorkflowPermissions())
                .canApprovePullRequestReviews(from.canApprovePullRequestReviews());
    }

    public GitHubActionsSetDefaultWorkflowPermissionsBuilder defaultWorkflowPermissions(final GitHubActionsDefaultWorkflowPermissions defaultWorkflowPermissions) {
        this.defaultWorkflowPermissions = defaultWorkflowPermissions;
        return this;
    }

    public GitHubActionsSetDefaultWorkflowPermissionsBuilder canApprovePullRequestReviews(final Boolean canApprovePullRequestReviews) {
        this.canApprovePullRequestReviews = canApprovePullRequestReviews;
        return this;
    }

    public GitHubActionsSetDefaultWorkflowPermissions build() {
        return new GitHubActionsSetDefaultWorkflowPermissions(defaultWorkflowPermissions, canApprovePullRequestReviews);
    }
}
