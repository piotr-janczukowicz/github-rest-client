package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetEnterpriseAppsModelPoliciesResponseBuilder {

    private List<GitHubGetEnterpriseAppsModelPoliciesResponseModel> models;

    private GitHubGetEnterpriseAppsModelPoliciesResponseBuilder() {}

    public static GitHubGetEnterpriseAppsModelPoliciesResponseBuilder builder() {
        return new GitHubGetEnterpriseAppsModelPoliciesResponseBuilder();
    }

    public static GitHubGetEnterpriseAppsModelPoliciesResponseBuilder builder(final GitHubGetEnterpriseAppsModelPoliciesResponse from) {
        return new GitHubGetEnterpriseAppsModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponseBuilder models(final List<GitHubGetEnterpriseAppsModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubGetEnterpriseAppsModelPoliciesResponse build() {
        return new GitHubGetEnterpriseAppsModelPoliciesResponse(models);
    }
}
