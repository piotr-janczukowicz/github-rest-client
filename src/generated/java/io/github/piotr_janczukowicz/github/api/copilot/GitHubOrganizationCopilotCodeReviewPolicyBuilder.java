package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationCopilotCodeReviewPolicyBuilder {

    private GitHubOrganizationCopilotCodeReviewPolicyConfiguredState configuredState;
    private GitHubOrganizationCopilotCodeReviewPolicyEffectiveState effectiveState;
    private boolean editable;
    private GitHubOrganizationCopilotCodeReviewPolicyManagedBy managedBy;

    private GitHubOrganizationCopilotCodeReviewPolicyBuilder() {}

    public static GitHubOrganizationCopilotCodeReviewPolicyBuilder builder() {
        return new GitHubOrganizationCopilotCodeReviewPolicyBuilder();
    }

    public static GitHubOrganizationCopilotCodeReviewPolicyBuilder builder(final GitHubOrganizationCopilotCodeReviewPolicy from) {
        return new GitHubOrganizationCopilotCodeReviewPolicyBuilder()
                .configuredState(from.configuredState())
                .effectiveState(from.effectiveState())
                .editable(from.editable())
                .managedBy(from.managedBy());
    }

    public GitHubOrganizationCopilotCodeReviewPolicyBuilder configuredState(final GitHubOrganizationCopilotCodeReviewPolicyConfiguredState configuredState) {
        this.configuredState = configuredState;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewPolicyBuilder effectiveState(final GitHubOrganizationCopilotCodeReviewPolicyEffectiveState effectiveState) {
        this.effectiveState = effectiveState;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewPolicyBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewPolicyBuilder managedBy(final GitHubOrganizationCopilotCodeReviewPolicyManagedBy managedBy) {
        this.managedBy = managedBy;
        return this;
    }

    public GitHubOrganizationCopilotCodeReviewPolicy build() {
        return new GitHubOrganizationCopilotCodeReviewPolicy(configuredState, effectiveState, editable, managedBy);
    }
}
