package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetEnterpriseModelPoliciesResponseBuilder {

    private GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability defaultAvailability;
    private List<GitHubGetEnterpriseModelPoliciesResponseModel> models;

    private GitHubGetEnterpriseModelPoliciesResponseBuilder() {}

    public static GitHubGetEnterpriseModelPoliciesResponseBuilder builder() {
        return new GitHubGetEnterpriseModelPoliciesResponseBuilder();
    }

    public static GitHubGetEnterpriseModelPoliciesResponseBuilder builder(final GitHubGetEnterpriseModelPoliciesResponse from) {
        return new GitHubGetEnterpriseModelPoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubGetEnterpriseModelPoliciesResponseBuilder defaultAvailability(final GitHubGetEnterpriseModelPoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponseBuilder models(final List<GitHubGetEnterpriseModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubGetEnterpriseModelPoliciesResponse build() {
        return new GitHubGetEnterpriseModelPoliciesResponse(defaultAvailability, models);
    }
}
