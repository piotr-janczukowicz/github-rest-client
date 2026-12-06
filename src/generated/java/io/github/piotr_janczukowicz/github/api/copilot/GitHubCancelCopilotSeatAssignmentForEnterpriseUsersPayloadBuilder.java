package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder {

    private List<String> selectedUsernames;

    private GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder builder(final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload from) {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder()
                .selectedUsernames(from.selectedUsernames());
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayloadBuilder selectedUsernames(final List<String> selectedUsernames) {
        this.selectedUsernames = selectedUsernames;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload build() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload(selectedUsernames);
    }
}
