package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder {

    private String modelName;
    private GitHubUpdateEnterpriseAppsModelPoliciesPolicyState policyState;

    private GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder() {}

    public static GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder builder() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder builder(final GitHubUpdateEnterpriseAppsModelPoliciesModel from) {
        return new GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder()
                .modelName(from.modelName())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesModelBuilder policyState(final GitHubUpdateEnterpriseAppsModelPoliciesPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesModel build() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesModel(modelName, policyState);
    }
}
