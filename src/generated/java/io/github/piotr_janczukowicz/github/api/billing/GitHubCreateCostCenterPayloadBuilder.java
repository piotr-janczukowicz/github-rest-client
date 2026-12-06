package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCostCenterPayloadBuilder {

    private String name;
    private Boolean aiCreditPoolEnabled;

    private GitHubCreateCostCenterPayloadBuilder() {}

    public static GitHubCreateCostCenterPayloadBuilder builder() {
        return new GitHubCreateCostCenterPayloadBuilder();
    }

    public static GitHubCreateCostCenterPayloadBuilder builder(final GitHubCreateCostCenterPayload from) {
        return new GitHubCreateCostCenterPayloadBuilder()
                .name(from.name())
                .aiCreditPoolEnabled(from.aiCreditPoolEnabled());
    }

    public GitHubCreateCostCenterPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCostCenterPayloadBuilder aiCreditPoolEnabled(final Boolean aiCreditPoolEnabled) {
        this.aiCreditPoolEnabled = aiCreditPoolEnabled;
        return this;
    }

    public GitHubCreateCostCenterPayload build() {
        return new GitHubCreateCostCenterPayload(name, aiCreditPoolEnabled);
    }
}
