package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseFeaturePoliciesResponseBuilder {

    private GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability defaultAvailability;

    private GitHubGetEnterpriseFeaturePoliciesResponseBuilder() {}

    public static GitHubGetEnterpriseFeaturePoliciesResponseBuilder builder() {
        return new GitHubGetEnterpriseFeaturePoliciesResponseBuilder();
    }

    public static GitHubGetEnterpriseFeaturePoliciesResponseBuilder builder(final GitHubGetEnterpriseFeaturePoliciesResponse from) {
        return new GitHubGetEnterpriseFeaturePoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubGetEnterpriseFeaturePoliciesResponseBuilder defaultAvailability(final GitHubGetEnterpriseFeaturePoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubGetEnterpriseFeaturePoliciesResponse build() {
        return new GitHubGetEnterpriseFeaturePoliciesResponse(defaultAvailability);
    }
}
