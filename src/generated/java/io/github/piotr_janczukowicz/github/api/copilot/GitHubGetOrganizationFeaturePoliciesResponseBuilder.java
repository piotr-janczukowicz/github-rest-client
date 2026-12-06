package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrganizationFeaturePoliciesResponseBuilder {

    private GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability defaultAvailability;

    private GitHubGetOrganizationFeaturePoliciesResponseBuilder() {}

    public static GitHubGetOrganizationFeaturePoliciesResponseBuilder builder() {
        return new GitHubGetOrganizationFeaturePoliciesResponseBuilder();
    }

    public static GitHubGetOrganizationFeaturePoliciesResponseBuilder builder(final GitHubGetOrganizationFeaturePoliciesResponse from) {
        return new GitHubGetOrganizationFeaturePoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubGetOrganizationFeaturePoliciesResponseBuilder defaultAvailability(final GitHubGetOrganizationFeaturePoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubGetOrganizationFeaturePoliciesResponse build() {
        return new GitHubGetOrganizationFeaturePoliciesResponse(defaultAvailability);
    }
}
