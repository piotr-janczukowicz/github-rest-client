package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder {

    private GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder builder(final GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability from) {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityBuilder policyState(final GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability build() {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability(policyState);
    }
}
