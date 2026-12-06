package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateOrganizationModelPoliciesModelBuilder {

    private String modelName;
    private GitHubUpdateOrganizationModelPoliciesModelPolicyState policyState;

    private GitHubUpdateOrganizationModelPoliciesModelBuilder() {}

    public static GitHubUpdateOrganizationModelPoliciesModelBuilder builder() {
        return new GitHubUpdateOrganizationModelPoliciesModelBuilder();
    }

    public static GitHubUpdateOrganizationModelPoliciesModelBuilder builder(final GitHubUpdateOrganizationModelPoliciesModel from) {
        return new GitHubUpdateOrganizationModelPoliciesModelBuilder()
                .modelName(from.modelName())
                .policyState(from.policyState());
    }

    public GitHubUpdateOrganizationModelPoliciesModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesModelBuilder policyState(final GitHubUpdateOrganizationModelPoliciesModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateOrganizationModelPoliciesModel build() {
        return new GitHubUpdateOrganizationModelPoliciesModel(modelName, policyState);
    }
}
