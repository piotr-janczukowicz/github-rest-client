package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder {

    private String modelName;
    private GitHubUpdateEnterpriseTeamModelPoliciesPolicyState policyState;

    private GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder() {}

    public static GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder builder(final GitHubUpdateEnterpriseTeamModelPoliciesModel from) {
        return new GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder()
                .modelName(from.modelName())
                .policyState(from.policyState());
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder modelName(final String modelName) {
        this.modelName = modelName;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesModelBuilder policyState(final GitHubUpdateEnterpriseTeamModelPoliciesPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesModel build() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesModel(modelName, policyState);
    }
}
