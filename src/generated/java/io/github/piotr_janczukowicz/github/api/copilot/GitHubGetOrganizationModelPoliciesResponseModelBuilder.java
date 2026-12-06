package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrganizationModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubGetOrganizationModelPoliciesResponseModelPolicyState policyState;

    private GitHubGetOrganizationModelPoliciesResponseModelBuilder() {}

    public static GitHubGetOrganizationModelPoliciesResponseModelBuilder builder() {
        return new GitHubGetOrganizationModelPoliciesResponseModelBuilder();
    }

    public static GitHubGetOrganizationModelPoliciesResponseModelBuilder builder(final GitHubGetOrganizationModelPoliciesResponseModel from) {
        return new GitHubGetOrganizationModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState());
    }

    public GitHubGetOrganizationModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseModelBuilder policyState(final GitHubGetOrganizationModelPoliciesResponseModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetOrganizationModelPoliciesResponseModel build() {
        return new GitHubGetOrganizationModelPoliciesResponseModel(modelName, displayName, policyState);
    }
}
