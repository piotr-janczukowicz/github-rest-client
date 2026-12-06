package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder {

    private int seatsCancelled;

    private GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder builder(final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse from) {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder()
                .seatsCancelled(from.seatsCancelled());
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponseBuilder seatsCancelled(final int seatsCancelled) {
        this.seatsCancelled = seatsCancelled;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse build() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse(seatsCancelled);
    }
}
