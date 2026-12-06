package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder {

    private GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState policyState;
    private boolean editable;

    private GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder builder(final GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability from) {
        return new GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState())
                .editable(from.editable());
    }

    public GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailabilityBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability build() {
        return new GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability(policyState, editable);
    }
}
