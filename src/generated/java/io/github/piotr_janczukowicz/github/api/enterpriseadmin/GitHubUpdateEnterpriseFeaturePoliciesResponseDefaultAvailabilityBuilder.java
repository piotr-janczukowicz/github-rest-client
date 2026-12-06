package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder {

    private GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder builder(final GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability from) {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability build() {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability(policyState);
    }
}
