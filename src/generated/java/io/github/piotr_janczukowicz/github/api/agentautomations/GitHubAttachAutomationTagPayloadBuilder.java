package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttachAutomationTagPayloadBuilder {

    private String expectedTagMembershipVersion;

    private GitHubAttachAutomationTagPayloadBuilder() {}

    public static GitHubAttachAutomationTagPayloadBuilder builder() {
        return new GitHubAttachAutomationTagPayloadBuilder();
    }

    public static GitHubAttachAutomationTagPayloadBuilder builder(final GitHubAttachAutomationTagPayload from) {
        return new GitHubAttachAutomationTagPayloadBuilder()
                .expectedTagMembershipVersion(from.expectedTagMembershipVersion());
    }

    public GitHubAttachAutomationTagPayloadBuilder expectedTagMembershipVersion(final String expectedTagMembershipVersion) {
        this.expectedTagMembershipVersion = expectedTagMembershipVersion;
        return this;
    }

    public GitHubAttachAutomationTagPayload build() {
        return new GitHubAttachAutomationTagPayload(expectedTagMembershipVersion);
    }
}
