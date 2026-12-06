package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder {

    private GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState policyState;

    private GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder builder(final GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability from) {
        return new GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubGetEnterpriseModelPoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability build() {
        return new GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability(policyState);
    }
}
