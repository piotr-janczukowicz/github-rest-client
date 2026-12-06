package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubUpdateEnterpriseModelPoliciesResponsePolicyState policyState;

    private GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder builder(final GitHubUpdateEnterpriseModelPoliciesResponseModel from) {
        return new GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseModelBuilder policyState(final GitHubUpdateEnterpriseModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseModel build() {
        return new GitHubUpdateEnterpriseModelPoliciesResponseModel(modelName, displayName, policyState);
    }
}
