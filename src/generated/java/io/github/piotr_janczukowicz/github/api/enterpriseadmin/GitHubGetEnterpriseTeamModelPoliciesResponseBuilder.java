package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetEnterpriseTeamModelPoliciesResponseBuilder {

    private List<GitHubGetEnterpriseTeamModelPoliciesResponseModel> models;

    private GitHubGetEnterpriseTeamModelPoliciesResponseBuilder() {}

    public static GitHubGetEnterpriseTeamModelPoliciesResponseBuilder builder() {
        return new GitHubGetEnterpriseTeamModelPoliciesResponseBuilder();
    }

    public static GitHubGetEnterpriseTeamModelPoliciesResponseBuilder builder(final GitHubGetEnterpriseTeamModelPoliciesResponse from) {
        return new GitHubGetEnterpriseTeamModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponseBuilder models(final List<GitHubGetEnterpriseTeamModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubGetEnterpriseTeamModelPoliciesResponse build() {
        return new GitHubGetEnterpriseTeamModelPoliciesResponse(models);
    }
}
