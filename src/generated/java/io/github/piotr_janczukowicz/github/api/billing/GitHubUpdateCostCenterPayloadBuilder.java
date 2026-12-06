package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCostCenterPayloadBuilder {

    private String name;
    private Boolean aiCreditPoolEnabled;

    private GitHubUpdateCostCenterPayloadBuilder() {}

    public static GitHubUpdateCostCenterPayloadBuilder builder() {
        return new GitHubUpdateCostCenterPayloadBuilder();
    }

    public static GitHubUpdateCostCenterPayloadBuilder builder(final GitHubUpdateCostCenterPayload from) {
        return new GitHubUpdateCostCenterPayloadBuilder()
                .name(from.name())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled());
    }

    public GitHubUpdateCostCenterPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCostCenterPayloadBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubUpdateCostCenterPayload build() {
        return new GitHubUpdateCostCenterPayload(name, aiCreditPoolEnabled);
    }
}
