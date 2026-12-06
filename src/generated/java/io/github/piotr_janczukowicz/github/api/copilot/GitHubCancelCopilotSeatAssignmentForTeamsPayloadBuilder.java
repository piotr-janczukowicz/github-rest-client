package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder {

    private List<String> selectedTeams;

    private GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder builder(final GitHubCancelCopilotSeatAssignmentForTeamsPayload from) {
        return new GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder()
                .selectedTeams(from.selectedTeams());
    }

    public GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder selectedTeams(final List<String> selectedTeams) {
        this.selectedTeams = selectedTeams;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForTeamsPayload build() {
        return new GitHubCancelCopilotSeatAssignmentForTeamsPayload(selectedTeams);
    }
}
