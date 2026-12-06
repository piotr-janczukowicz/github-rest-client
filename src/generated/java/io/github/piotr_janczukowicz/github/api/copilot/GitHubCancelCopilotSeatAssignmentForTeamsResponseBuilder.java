package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder {

    private int seatsCancelled;

    private GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder builder(final GitHubCancelCopilotSeatAssignmentForTeamsResponse from) {
        return new GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder()
                .seatsCancelled(from.seatsCancelled());
    }

    public GitHubCancelCopilotSeatAssignmentForTeamsResponseBuilder seatsCancelled(final int seatsCancelled) {
        this.seatsCancelled = seatsCancelled;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForTeamsResponse build() {
        return new GitHubCancelCopilotSeatAssignmentForTeamsResponse(seatsCancelled);
    }
}
