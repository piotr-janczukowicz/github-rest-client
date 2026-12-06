package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder {

    private List<GitHubUpdateEnterpriseAppsModelPoliciesResponseModel> models;

    private GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder() {}

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder builder() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder builder(final GitHubUpdateEnterpriseAppsModelPoliciesResponse from) {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponseBuilder models(final List<GitHubUpdateEnterpriseAppsModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesResponse build() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesResponse(models);
    }
}
