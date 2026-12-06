package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState policyState;
    private GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState enterprisePolicyState;
    private boolean editable;
    private Boolean requiredForCopilotFusionMax;

    private GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder() {}

    public static GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder builder() {
        return new GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder();
    }

    public static GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder builder(final GitHubGetEnterpriseFusionModelPoliciesResponseModel from) {
        return new GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable())
                .requiredForCopilotFusionMax(from.requiredForCopilotFusionMax());
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder policyState(final GitHubGetEnterpriseFusionModelPoliciesResponseModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubGetEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModelBuilder requiredForCopilotFusionMax(final Boolean requiredForCopilotFusionMax) {
        this.requiredForCopilotFusionMax = requiredForCopilotFusionMax;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseModel build() {
        return new GitHubGetEnterpriseFusionModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable, requiredForCopilotFusionMax);
    }
}
