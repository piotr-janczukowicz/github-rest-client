package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder {

    private List<String> selectedEnterpriseTeams;

    private GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder() {}

    public static GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder builder() {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder();
    }

    public static GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder builder(final GitHubAddCopilotSeatsForEnterpriseTeamsPayload from) {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder()
                .selectedEnterpriseTeams(from.selectedEnterpriseTeams());
    }

    public GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder selectedEnterpriseTeams(final List<String> selectedEnterpriseTeams) {
        this.selectedEnterpriseTeams = selectedEnterpriseTeams;
        return this;
    }

    public GitHubAddCopilotSeatsForEnterpriseTeamsPayload build() {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsPayload(selectedEnterpriseTeams);
    }
}
