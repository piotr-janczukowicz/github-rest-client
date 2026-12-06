package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetOrganizationCodeReviewPolicyPayloadBuilder {

    private GitHubSetOrganizationCodeReviewPolicyState state;

    private GitHubSetOrganizationCodeReviewPolicyPayloadBuilder() {}

    public static GitHubSetOrganizationCodeReviewPolicyPayloadBuilder builder() {
        return new GitHubSetOrganizationCodeReviewPolicyPayloadBuilder();
    }

    public static GitHubSetOrganizationCodeReviewPolicyPayloadBuilder builder(final GitHubSetOrganizationCodeReviewPolicyPayload from) {
        return new GitHubSetOrganizationCodeReviewPolicyPayloadBuilder()
                .state(from.state());
    }

    public GitHubSetOrganizationCodeReviewPolicyPayloadBuilder state(final GitHubSetOrganizationCodeReviewPolicyState state) {
        this.state = state;
        return this;
    }

    public GitHubSetOrganizationCodeReviewPolicyPayload build() {
        return new GitHubSetOrganizationCodeReviewPolicyPayload(state);
    }
}
