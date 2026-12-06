package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder {

    private GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder builder(final GitHubUpdateOrganizationModelPoliciesDefaultAvailability from) {
        return new GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityBuilder policyState(final GitHubUpdateOrganizationModelPoliciesDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesDefaultAvailability build() {
        return new GitHubUpdateOrganizationModelPoliciesDefaultAvailability(policyState);
    }
}
