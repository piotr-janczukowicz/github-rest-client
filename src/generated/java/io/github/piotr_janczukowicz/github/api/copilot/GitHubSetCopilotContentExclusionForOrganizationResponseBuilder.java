package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotContentExclusionForOrganizationResponseBuilder {

    private String message;

    private GitHubSetCopilotContentExclusionForOrganizationResponseBuilder() {}

    public static GitHubSetCopilotContentExclusionForOrganizationResponseBuilder builder() {
        return new GitHubSetCopilotContentExclusionForOrganizationResponseBuilder();
    }

    public static GitHubSetCopilotContentExclusionForOrganizationResponseBuilder builder(final GitHubSetCopilotContentExclusionForOrganizationResponse from) {
        return new GitHubSetCopilotContentExclusionForOrganizationResponseBuilder()
                .message(from.message());
    }

    public GitHubSetCopilotContentExclusionForOrganizationResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubSetCopilotContentExclusionForOrganizationResponse build() {
        return new GitHubSetCopilotContentExclusionForOrganizationResponse(message);
    }
}
