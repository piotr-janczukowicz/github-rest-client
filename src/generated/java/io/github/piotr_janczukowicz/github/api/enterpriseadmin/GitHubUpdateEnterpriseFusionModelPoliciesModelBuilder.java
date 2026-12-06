package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder {

    private String modelName;
    private GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState policyState;

    private GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder() {}

    public static GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder builder() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder builder(final GitHubUpdateEnterpriseFusionModelPoliciesModel from) {
        return new GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder()
                .modelName(from.modelName())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesModelBuilder policyState(final GitHubUpdateEnterpriseFusionModelPoliciesModelPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesModel build() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesModel(modelName, policyState);
    }
}
