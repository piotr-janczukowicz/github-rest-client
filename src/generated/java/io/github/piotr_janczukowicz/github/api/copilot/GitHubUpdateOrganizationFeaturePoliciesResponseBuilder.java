package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationFeaturePoliciesResponseBuilder {

    private GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability defaultAvailability;

    private GitHubUpdateOrganizationFeaturePoliciesResponseBuilder() {}

    public static GitHubUpdateOrganizationFeaturePoliciesResponseBuilder builder() {
        return new GitHubUpdateOrganizationFeaturePoliciesResponseBuilder();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesResponseBuilder builder(final GitHubUpdateOrganizationFeaturePoliciesResponse from) {
        return new GitHubUpdateOrganizationFeaturePoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubUpdateOrganizationFeaturePoliciesResponseBuilder defaultAvailability(final GitHubUpdateOrganizationFeaturePoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateOrganizationFeaturePoliciesResponse build() {
        return new GitHubUpdateOrganizationFeaturePoliciesResponse(defaultAvailability);
    }
}
