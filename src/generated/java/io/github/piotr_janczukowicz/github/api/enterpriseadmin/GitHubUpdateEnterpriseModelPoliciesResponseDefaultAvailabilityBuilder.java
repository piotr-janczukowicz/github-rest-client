package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder {

    private GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder builder(final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability from) {
        return new GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability build() {
        return new GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability(policyState);
    }
}
