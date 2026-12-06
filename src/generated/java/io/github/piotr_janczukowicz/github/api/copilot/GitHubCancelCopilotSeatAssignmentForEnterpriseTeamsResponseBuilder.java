package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder {

    private int seatsCancelled;

    private GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder builder(final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse from) {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder()
                .seatsCancelled(from.seatsCancelled());
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponseBuilder seatsCancelled(final int seatsCancelled) {
        this.seatsCancelled = seatsCancelled;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse build() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse(seatsCancelled);
    }
}
