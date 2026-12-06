package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetOrganizationModelPoliciesResponseBuilder {

    private GitHubGetOrganizationModelPoliciesResponseDefaultAvailability defaultAvailability;
    private List<GitHubGetOrganizationModelPoliciesResponseModel> models;

    private GitHubGetOrganizationModelPoliciesResponseBuilder() {}

    public static GitHubGetOrganizationModelPoliciesResponseBuilder builder() {
        return new GitHubGetOrganizationModelPoliciesResponseBuilder();
    }

    public static GitHubGetOrganizationModelPoliciesResponseBuilder builder(final GitHubGetOrganizationModelPoliciesResponse from) {
        return new GitHubGetOrganizationModelPoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubGetOrganizationModelPoliciesResponseBuilder defaultAvailability(final GitHubGetOrganizationModelPoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseBuilder models(final List<GitHubGetOrganizationModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponse build() {
        return new GitHubGetOrganizationModelPoliciesResponse(defaultAvailability, models);
    }
}
