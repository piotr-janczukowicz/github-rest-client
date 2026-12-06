package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder {

    private List<GitHubUpdateEnterpriseTeamModelPoliciesResponseModel> models;

    private GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder() {}

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder builder() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder builder(final GitHubUpdateEnterpriseTeamModelPoliciesResponse from) {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponseBuilder models(final List<GitHubUpdateEnterpriseTeamModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesResponse build() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesResponse(models);
    }
}
