package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseCopilotCodeReviewPolicyBuilder {

    private GitHubEnterpriseCopilotCodeReviewPolicyPolicyState policyState;

    private GitHubEnterpriseCopilotCodeReviewPolicyBuilder() {}

    public static GitHubEnterpriseCopilotCodeReviewPolicyBuilder builder() {
        return new GitHubEnterpriseCopilotCodeReviewPolicyBuilder();
    }

    public static GitHubEnterpriseCopilotCodeReviewPolicyBuilder builder(final GitHubEnterpriseCopilotCodeReviewPolicy from) {
        return new GitHubEnterpriseCopilotCodeReviewPolicyBuilder()
                .policyState(from.policyState());
    }

    public GitHubEnterpriseCopilotCodeReviewPolicyBuilder policyState(final GitHubEnterpriseCopilotCodeReviewPolicyPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubEnterpriseCopilotCodeReviewPolicy build() {
        return new GitHubEnterpriseCopilotCodeReviewPolicy(policyState);
    }
}
