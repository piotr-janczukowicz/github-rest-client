package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder {

    private GitHubSetEnterpriseCopilotInTheCloudPolicyState policyState;

    private GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder() {}

    public static GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder() {
        return new GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder();
    }

    public static GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder builder(final GitHubSetEnterpriseCopilotInTheCloudPolicyPayload from) {
        return new GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder()
                .policyState(from.policyState());
    }

    public GitHubSetEnterpriseCopilotInTheCloudPolicyPayloadBuilder policyState(final GitHubSetEnterpriseCopilotInTheCloudPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubSetEnterpriseCopilotInTheCloudPolicyPayload build() {
        return new GitHubSetEnterpriseCopilotInTheCloudPolicyPayload(policyState);
    }
}
