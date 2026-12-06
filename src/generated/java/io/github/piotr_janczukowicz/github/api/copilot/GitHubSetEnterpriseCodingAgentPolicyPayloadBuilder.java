package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder {

    private GitHubCodingAgentPolicyState policyState;

    private GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder() {}

    public static GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder builder() {
        return new GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder();
    }

    public static GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder builder(final GitHubSetEnterpriseCodingAgentPolicyPayload from) {
        return new GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder()
                .policyState(from.policyState());
    }

    public GitHubSetEnterpriseCodingAgentPolicyPayloadBuilder policyState(final GitHubCodingAgentPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubSetEnterpriseCodingAgentPolicyPayload build() {
        return new GitHubSetEnterpriseCodingAgentPolicyPayload(policyState);
    }
}
