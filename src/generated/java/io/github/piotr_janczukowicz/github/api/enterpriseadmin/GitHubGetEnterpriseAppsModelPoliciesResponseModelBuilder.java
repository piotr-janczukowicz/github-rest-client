package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState policyState;
    private GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState enterprisePolicyState;
    private boolean editable;

    private GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder() {}

    public static GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder builder() {
        return new GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder();
    }

    public static GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder builder(final GitHubGetEnterpriseAppsModelPoliciesResponseModel from) {
        return new GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable());
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder policyState(final GitHubGetEnterpriseAppsModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubGetEnterpriseAppsModelPoliciesResponseEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseModel build() {
        return new GitHubGetEnterpriseAppsModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable);
    }
}
