package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubGetEnterpriseModelPoliciesResponsePolicyState policyState;

    private GitHubGetEnterpriseModelPoliciesResponseModelBuilder() {}

    public static GitHubGetEnterpriseModelPoliciesResponseModelBuilder builder() {
        return new GitHubGetEnterpriseModelPoliciesResponseModelBuilder();
    }

    public static GitHubGetEnterpriseModelPoliciesResponseModelBuilder builder(final GitHubGetEnterpriseModelPoliciesResponseModel from) {
        return new GitHubGetEnterpriseModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState());
    }

    public GitHubGetEnterpriseModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponseModelBuilder policyState(final GitHubGetEnterpriseModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponseModel build() {
        return new GitHubGetEnterpriseModelPoliciesResponseModel(modelName, displayName, policyState);
    }
}
