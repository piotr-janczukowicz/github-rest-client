package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder builder(final GitHubCancelCopilotSeatAssignmentForUsersPayload from) {
        return new GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForUsersPayload build() {
        return new GitHubCancelCopilotSeatAssignmentForUsersPayload(selectedUsernames);
    }
}
