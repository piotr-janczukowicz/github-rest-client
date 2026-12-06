package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder {

    private GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState;
    private boolean editable;

    private GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder builder(final GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability from) {
        return new GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState())
                .editable(from.editable());
    }

    public GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability build() {
        return new GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability(policyState, editable);
    }
}
