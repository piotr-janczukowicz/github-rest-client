package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder {

    private List<GitHubUpdateEnterpriseFusionModelPoliciesResponseModel> models;

    private GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder() {}

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder builder() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder builder(final GitHubUpdateEnterpriseFusionModelPoliciesResponse from) {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponseBuilder models(final List<GitHubUpdateEnterpriseFusionModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesResponse build() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesResponse(models);
    }
}
