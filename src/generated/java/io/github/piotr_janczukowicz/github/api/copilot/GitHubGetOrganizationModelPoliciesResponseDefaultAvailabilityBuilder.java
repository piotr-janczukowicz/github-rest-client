package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder {

    private GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState policyState;
    private boolean editable;

    private GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder builder(final GitHubGetOrganizationModelPoliciesResponseDefaultAvailability from) {
        return new GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState())
                .editable(from.editable());
    }

    public GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseDefaultAvailabilityBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseDefaultAvailability build() {
        return new GitHubGetOrganizationModelPoliciesResponseDefaultAvailability(policyState, editable);
    }
}
