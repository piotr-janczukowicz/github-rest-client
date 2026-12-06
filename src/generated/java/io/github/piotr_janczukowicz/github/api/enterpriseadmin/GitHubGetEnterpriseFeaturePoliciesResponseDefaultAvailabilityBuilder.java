package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder {

    private GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState;

    private GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder() {}

    public static GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder builder() {
        return new GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder();
    }

    public static GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder builder(final GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability from) {
        return new GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityBuilder policyState(final GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability build() {
        return new GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability(policyState);
    }
}
