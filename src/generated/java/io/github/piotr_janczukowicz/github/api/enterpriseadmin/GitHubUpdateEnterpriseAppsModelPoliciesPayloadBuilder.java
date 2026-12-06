package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder {

    private List<GitHubUpdateEnterpriseAppsModelPoliciesModel> models;

    private GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder() {}

    public static GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder builder(final GitHubUpdateEnterpriseAppsModelPoliciesPayload from) {
        return new GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesPayloadBuilder models(final List<GitHubUpdateEnterpriseAppsModelPoliciesModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseAppsModelPoliciesPayload build() {
        return new GitHubUpdateEnterpriseAppsModelPoliciesPayload(models);
    }
}
