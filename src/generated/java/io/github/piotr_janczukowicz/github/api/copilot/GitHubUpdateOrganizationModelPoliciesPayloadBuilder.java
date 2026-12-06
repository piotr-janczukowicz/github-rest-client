package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesPayloadBuilder {

    private GitHubUpdateOrganizationModelPoliciesDefaultAvailability defaultAvailability;
    private List<GitHubUpdateOrganizationModelPoliciesModel> models;

    private GitHubUpdateOrganizationModelPoliciesPayloadBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesPayloadBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesPayloadBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesPayloadBuilder builder(final GitHubUpdateOrganizationModelPoliciesPayload from) {
        return new GitHubUpdateOrganizationModelPoliciesPayloadBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubUpdateOrganizationModelPoliciesPayloadBuilder defaultAvailability(final GitHubUpdateOrganizationModelPoliciesDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesPayloadBuilder models(final List<GitHubUpdateOrganizationModelPoliciesModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesPayload build() {
        return new GitHubUpdateOrganizationModelPoliciesPayload(defaultAvailability, models);
    }
}
