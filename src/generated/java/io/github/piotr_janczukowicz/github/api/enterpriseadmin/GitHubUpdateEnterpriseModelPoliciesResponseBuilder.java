package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseModelPoliciesResponseBuilder {

    private GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability defaultAvailability;
    private List<GitHubUpdateEnterpriseModelPoliciesResponseModel> models;

    private GitHubUpdateEnterpriseModelPoliciesResponseBuilder() {}

    public static GitHubUpdateEnterpriseModelPoliciesResponseBuilder builder() {
        return new GitHubUpdateEnterpriseModelPoliciesResponseBuilder();
    }

    public static GitHubUpdateEnterpriseModelPoliciesResponseBuilder builder(final GitHubUpdateEnterpriseModelPoliciesResponse from) {
        return new GitHubUpdateEnterpriseModelPoliciesResponseBuilder()
                .defaultAvailability(from.defaultAvailability())
                .models(from.models());
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseBuilder defaultAvailability(final GitHubUpdateEnterpriseModelPoliciesResponseDefaultAvailability defaultAvailability) {
        this.defaultAvailability = defaultAvailability;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponseBuilder models(final List<GitHubUpdateEnterpriseModelPoliciesResponseModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseModelPoliciesResponse build() {
        return new GitHubUpdateEnterpriseModelPoliciesResponse(defaultAvailability, models);
    }
}
