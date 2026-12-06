package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder {

    private GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState policyState;

    private GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder() {}

    public static GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder builder() {
        return new GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder builder(final GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability from) {
        return new GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder()
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityBuilder policyState(final GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailabilityPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability build() {
        return new GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability(policyState);
    }
}
