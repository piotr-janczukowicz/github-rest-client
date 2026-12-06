package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState policyState;

    private GitHubUpdateOrganizationModelPoliciesResponseModelBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesResponseModelBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesResponseModelBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesResponseModelBuilder builder(final GitHubUpdateOrganizationModelPoliciesResponseModel from) {
        return new GitHubUpdateOrganizationModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState());
    }

    public GitHubUpdateOrganizationModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseModelBuilder policyState(final GitHubUpdateOrganizationModelPoliciesResponseModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesResponseModel build() {
        return new GitHubUpdateOrganizationModelPoliciesResponseModel(modelName, displayName, policyState);
    }
}
