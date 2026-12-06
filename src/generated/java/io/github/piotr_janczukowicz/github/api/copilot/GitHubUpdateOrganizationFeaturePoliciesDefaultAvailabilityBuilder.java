package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder {

    private GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder() {}

    public static GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder builder(final GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability from) {
        return new GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityBuilder policyState(final GitHubUpdateOrganizationFeaturePoliciesDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability build() {
        return new GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability(policyState);
    }
}
