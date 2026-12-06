package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder {

    private String message;

    private GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder builder(final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse from) {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder()
                .message(from.message());
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse build() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse(message);
    }
}
