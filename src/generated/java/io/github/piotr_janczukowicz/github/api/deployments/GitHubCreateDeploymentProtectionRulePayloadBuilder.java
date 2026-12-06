package io.github.piotr_janczukowicz.github.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDeploymentProtectionRulePayloadBuilder {

    private Long integrationId;

    private GitHubCreateDeploymentProtectionRulePayloadBuilder() {}

    public static GitHubCreateDeploymentProtectionRulePayloadBuilder builder() {
        return new GitHubCreateDeploymentProtectionRulePayloadBuilder();
    }

    public static GitHubCreateDeploymentProtectionRulePayloadBuilder builder(final GitHubCreateDeploymentProtectionRulePayload from) {
        return new GitHubCreateDeploymentProtectionRulePayloadBuilder()
                .integrationId(from.integrationId());
    }

    public GitHubCreateDeploymentProtectionRulePayloadBuilder integrationId(final Long integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubCreateDeploymentProtectionRulePayload build() {
        return new GitHubCreateDeploymentProtectionRulePayload(integrationId);
    }
}
