package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesPayloadBuilder {

    private GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability defaultAvailability;
    private List<GitHubUpdateEnterpriseModelPoliciesPayloadModel> models;

    private GitHubUpdateEnterpriseModelPoliciesPayloadBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayloadBuilder builder(final GitHubUpdateEnterpriseModelPoliciesPayload from) {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadBuilder defaultAvailability(final GitHubUpdateEnterpriseModelPoliciesPayloadDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadBuilder models(final List<GitHubUpdateEnterpriseModelPoliciesPayloadModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesPayload build() {
        return new GitHubUpdateEnterpriseModelPoliciesPayload(defaultAvailability, models);
    }
}
