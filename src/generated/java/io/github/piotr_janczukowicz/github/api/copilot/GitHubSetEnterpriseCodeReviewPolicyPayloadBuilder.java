package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder {

    private GitHubSetEnterpriseCodeReviewPolicyPolicyState policyState;

    private GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder() {}

    public static GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder builder() {
        return new GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder();
    }

    public static GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder builder(final GitHubSetEnterpriseCodeReviewPolicyPayload from) {
        return new GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder()
                .policyState(from.policyState());
    }

    public GitHubSetEnterpriseCodeReviewPolicyPayloadBuilder policyState(final GitHubSetEnterpriseCodeReviewPolicyPolicyState policyState) {
        this.policyState = policyState;
        return this;
    }

    public GitHubSetEnterpriseCodeReviewPolicyPayload build() {
        return new GitHubSetEnterpriseCodeReviewPolicyPayload(policyState);
    }
}
