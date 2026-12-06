package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder {

    private int seatsCancelled;

    private GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder builder(final GitHubCancelCopilotSeatAssignmentForUsersResponse from) {
        return new GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder()
                .seatsCancelled(from.seatsCancelled());
    }

    public GitHubCancelCopilotSeatAssignmentForUsersResponseBuilder seatsCancelled(final int seatsCancelled) {
        this.seatsCancelled = seatsCancelled;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForUsersResponse build() {
        return new GitHubCancelCopilotSeatAssignmentForUsersResponse(seatsCancelled);
    }
}
