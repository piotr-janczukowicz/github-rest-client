package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder {

    private GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability defaultAvailability;

    private GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder() {}

    public static GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder builder(final GitHubUpdateEnterpriseFeaturePoliciesPayload from) {
        return new GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder()
                .defaultAvailability(from.defaultAvailability());
    }

    public GitHubUpdateEnterpriseFeaturePoliciesPayloadBuilder defaultAvailability(final GitHubUpdateEnterpriseFeaturePoliciesDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateEnterpriseFeaturePoliciesPayload build() {
        return new GitHubUpdateEnterpriseFeaturePoliciesPayload(defaultAvailability);
    }
}
