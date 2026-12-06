package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState policyState;
    private GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState enterprisePolicyState;
    private boolean editable;

    private GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder() {}

    public static GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder builder() {
        return new GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder();
    }

    public static GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder builder(final GitHubGetEnterpriseTeamModelPoliciesResponseModel from) {
        return new GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable());
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder policyState(final GitHubGetEnterpriseTeamModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubGetEnterpriseTeamModelPoliciesResponseEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseModel build() {
        return new GitHubGetEnterpriseTeamModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable);
    }
}
