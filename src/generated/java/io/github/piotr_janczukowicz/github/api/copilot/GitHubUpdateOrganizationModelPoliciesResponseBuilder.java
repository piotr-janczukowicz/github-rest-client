package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesResponseBuilder {

    private GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability defaultAvailability;
    private List<GitHubUpdateOrganizationModelPoliciesResponseModel> models;

    private GitHubUpdateOrganizationModelPoliciesResponseBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesResponseBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesResponseBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponseBuilder builder(final GitHubUpdateOrganizationModelPoliciesResponse from) {
        return new GitHubUpdateOrganizationModelPoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubUpdateOrganizationModelPoliciesResponseBuilder defaultAvailability(final GitHubUpdateOrganizationModelPoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseBuilder models(final List<GitHubUpdateOrganizationModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponse build() {
        return new GitHubUpdateOrganizationModelPoliciesResponse(defaultAvailability, models);
    }
}
