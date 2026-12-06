package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder {

    private String message;

    private GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder() {}

    public static GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder builder() {
        return new GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder();
    }

    public static GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder builder(final GitHubSetCopilotContentExclusionForEnterpriseResponse from) {
        return new GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder()
                .message(from.message());
    }

    public GitHubSetCopilotContentExclusionForEnterpriseResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubSetCopilotContentExclusionForEnterpriseResponse build() {
        return new GitHubSetCopilotContentExclusionForEnterpriseResponse(message);
    }
}
