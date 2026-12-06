package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder {

    private GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability defaultAvailability;

    private GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder() {}

    public static GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder builder() {
        return new GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder();
    }

    public static GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder builder(final GitHubUpdateOrganizationFeaturePoliciesPayload from) {
        return new GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubUpdateOrganizationFeaturePoliciesPayloadBuilder defaultAvailability(final GitHubUpdateOrganizationFeaturePoliciesDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateOrganizationFeaturePoliciesPayload build() {
        return new GitHubUpdateOrganizationFeaturePoliciesPayload(defaultAvailability);
    }
}
