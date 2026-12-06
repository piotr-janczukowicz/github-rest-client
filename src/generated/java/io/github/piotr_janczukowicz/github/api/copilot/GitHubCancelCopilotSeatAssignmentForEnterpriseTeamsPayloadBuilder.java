package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder {

    private List<String> selectedEnterpriseTeams;

    private GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder() {}

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder builder() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder();
    }

    public static GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder builder(final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload from) {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder()
                .selectedEnterpriseTeams(from.selectedEnterpriseTeams());
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayloadBuilder selectedEnterpriseTeams(final List<String> selectedEnterpriseTeams) {
        this.selectedEnterpriseTeams = selectedEnterpriseTeams;
        return this;
    }

    public GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload build() {
        return new GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload(selectedEnterpriseTeams);
    }
}
