package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetEnterpriseFusionModelPoliciesResponseBuilder {

    private List<GitHubGetEnterpriseFusionModelPoliciesResponseModel> models;

    private GitHubGetEnterpriseFusionModelPoliciesResponseBuilder() {}

    public static GitHubGetEnterpriseFusionModelPoliciesResponseBuilder builder() {
        return new GitHubGetEnterpriseFusionModelPoliciesResponseBuilder();
    }

    public static GitHubGetEnterpriseFusionModelPoliciesResponseBuilder builder(final GitHubGetEnterpriseFusionModelPoliciesResponse from) {
        return new GitHubGetEnterpriseFusionModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponseBuilder models(final List<GitHubGetEnterpriseFusionModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubGetEnterpriseFusionModelPoliciesResponse build() {
        return new GitHubGetEnterpriseFusionModelPoliciesResponse(models);
    }
}
