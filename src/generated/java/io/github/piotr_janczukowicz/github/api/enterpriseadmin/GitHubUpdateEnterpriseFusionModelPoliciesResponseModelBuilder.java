package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder {

    private String modelName;
    private String displayName;
    private GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState policyState;
    private GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState enterprisePolicyState;
    private boolean editable;
    private Boolean requiredForCopilotFusionMax;

    private GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder() {}

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder builder() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder builder(final GitHubUpdateEnterpriseFusionModelPoliciesResponseModel from) {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder()
                .modelName(from.modelName())
                .displayName(from.displayName())
                .policyState(from.policyState())
                .enterprisePolicyState(from.enterprisePolicyState())
                .editable(from.editable())
                .requiredForCopilotFusionMax(from.requiredForCopilotFusionMax());
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder policyState(final GitHubUpdateEnterpriseFusionModelPoliciesResponseModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder enterprisePolicyState(final GitHubUpdateEnterpriseFusionModelPoliciesResponseModelEnterprisePolicyState enterprisePolicyState) {
        this.enterprisePolicyState = enterprisePolicyState;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder editable(final boolean editable) {
        this.editable = editable;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModelBuilder requiredForCopilotFusionMax(final Boolean requiredForCopilotFusionMax) {
        this.requiredForCopilotFusionMax = requiredForCopilotFusionMax;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseModel build() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponseModel(modelName, displayName, policyState, enterprisePolicyState, editable, requiredForCopilotFusionMax);
    }
}
