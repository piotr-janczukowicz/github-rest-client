package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder {

    private GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState;
    private boolean editable;

    private GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder builder(final GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability from) {
        return new GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState())
                .editable(from.editable());
    }

    public GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailabilityBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability build() {
        return new GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability(policyState, editable);
    }
}
