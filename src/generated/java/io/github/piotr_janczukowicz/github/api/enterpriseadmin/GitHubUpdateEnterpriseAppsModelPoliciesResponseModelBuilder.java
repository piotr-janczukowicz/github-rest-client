package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState policyState;
    private GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState enterprisePolicyState;
    private boolean editable;

    private GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder() {}

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder builder() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder builder(final GitHubUpdateEnterpriseAppsModelPoliciesResponseModel from) {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable());
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder policyState(final GitHubUpdateEnterpriseAppsModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubUpdateEnterpriseAppsModelPoliciesResponseEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseModel build() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable);
    }
}
