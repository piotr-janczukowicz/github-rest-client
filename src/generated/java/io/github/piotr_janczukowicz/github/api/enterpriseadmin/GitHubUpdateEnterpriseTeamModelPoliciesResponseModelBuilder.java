package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState policyState;
    private GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState enterprisePolicyState;
    private boolean editable;

    private GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder() {}

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder builder() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder builder(final GitHubUpdateEnterpriseTeamModelPoliciesResponseModel from) {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable());
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder policyState(final GitHubUpdateEnterpriseTeamModelPoliciesResponsePolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubUpdateEnterpriseTeamModelPoliciesResponseEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseModel build() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable);
    }
}
