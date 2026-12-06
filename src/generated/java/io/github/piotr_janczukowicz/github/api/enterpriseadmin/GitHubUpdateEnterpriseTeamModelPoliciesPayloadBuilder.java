package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder {

    private List<GitHubUpdateEnterpriseTeamModelPoliciesModel> models;

    private GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder() {}

    public static GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder builder(final GitHubUpdateEnterpriseTeamModelPoliciesPayload from) {
        return new GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesPayloadBuilder models(final List<GitHubUpdateEnterpriseTeamModelPoliciesModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseTeamModelPoliciesPayload build() {
        return new GitHubUpdateEnterpriseTeamModelPoliciesPayload(models);
    }
}
