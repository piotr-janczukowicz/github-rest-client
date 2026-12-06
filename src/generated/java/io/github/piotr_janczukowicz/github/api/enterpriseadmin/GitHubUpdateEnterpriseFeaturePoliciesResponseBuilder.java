package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder {

    private GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability defaultAvailability;

    private GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder() {}

    public static GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder builder() {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder builder(final GitHubUpdateEnterpriseFeaturePoliciesResponse from) {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubUpdateEnterpriseFeaturePoliciesResponseBuilder defaultAvailability(final GitHubUpdateEnterpriseFeaturePoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateEnterpriseFeaturePoliciesResponse build() {
        return new GitHubUpdateEnterpriseFeaturePoliciesResponse(defaultAvailability);
    }
}
