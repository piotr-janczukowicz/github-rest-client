package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder {

    private List<GitHubUpdateEnterpriseFusionModelPoliciesModel> models;

    private GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder() {}

    public static GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder builder(final GitHubUpdateEnterpriseFusionModelPoliciesPayload from) {
        return new GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder()
                .models(from.models());
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesPayloadBuilder models(final List<GitHubUpdateEnterpriseFusionModelPoliciesModel> models) {
        this.models = models;
        return this;
    }

    public GitHubUpdateEnterpriseFusionModelPoliciesPayload build() {
        return new GitHubUpdateEnterpriseFusionModelPoliciesPayload(models);
    }
}
