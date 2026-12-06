package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubVisualStudioSubscriptionAssignmentBuilder {

    private String visualStudioSubscriptionEmail;
    private String subscriptionId;
    private String username;
    private Boolean manualMatch;

    private GitHubVisualStudioSubscriptionAssignmentBuilder() {}

    public static GitHubVisualStudioSubscriptionAssignmentBuilder builder() {
        return new GitHubVisualStudioSubscriptionAssignmentBuilder();
    }

    public static GitHubVisualStudioSubscriptionAssignmentBuilder builder(final GitHubVisualStudioSubscriptionAssignment from) {
        return new GitHubVisualStudioSubscriptionAssignmentBuilder()
                .visualStudioSubscriptionEmail(from.visualStudioSubscriptionEmail())
                .subscriptionId(from.subscriptionId())
                .username(from.username())
                .manualMatch(from.manualMatch());
    }

    public GitHubVisualStudioSubscriptionAssignmentBuilder visualStudioSubscriptionEmail(final String visualStudioSubscriptionEmail) {
        this.visualStudioSubscriptionEmail = visualStudioSubscriptionEmail;
        return this;
    }

    public GitHubVisualStudioSubscriptionAssignmentBuilder subscriptionId(final String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }

    public GitHubVisualStudioSubscriptionAssignmentBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubVisualStudioSubscriptionAssignmentBuilder manualMatch(final Boolean manualMatch) {
        this.manualMatch = manualMatch;
        return this;
    }

    public GitHubVisualStudioSubscriptionAssignment build() {
        return new GitHubVisualStudioSubscriptionAssignment(visualStudioSubscriptionEmail, subscriptionId, username, manualMatch);
    }
}
