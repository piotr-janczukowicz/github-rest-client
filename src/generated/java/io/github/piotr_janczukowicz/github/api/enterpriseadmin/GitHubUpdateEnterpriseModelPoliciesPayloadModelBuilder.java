package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder {

    private String modelName;
    private GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState policyState;

    private GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder builder(final GitHubUpdateEnterpriseModelPoliciesPayloadModel from) {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder()
                .modelName(from.modelName())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadModelBuilder policyState(final GitHubUpdateEnterpriseModelPoliciesPayloadModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesPayloadModel build() {
        return new GitHubUpdateEnterpriseModelPoliciesPayloadModel(modelName, policyState);
    }
}
