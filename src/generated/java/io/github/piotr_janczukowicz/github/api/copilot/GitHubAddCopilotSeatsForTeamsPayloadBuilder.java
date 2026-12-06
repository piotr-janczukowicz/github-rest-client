package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCopilotSeatsForTeamsPayloadBuilder {

    private List<String> selectedTeams;

    private GitHubAddCopilotSeatsForTeamsPayloadBuilder() {}

    public static GitHubAddCopilotSeatsForTeamsPayloadBuilder builder() {
        return new GitHubAddCopilotSeatsForTeamsPayloadBuilder();
    }

    public static GitHubAddCopilotSeatsForTeamsPayloadBuilder builder(final GitHubAddCopilotSeatsForTeamsPayload from) {
        return new GitHubAddCopilotSeatsForTeamsPayloadBuilder()
                .selectedTeams(from.selectedTeams());
    }

    public GitHubAddCopilotSeatsForTeamsPayloadBuilder selectedTeams(final List<String> selectedTeams) {
        this.selectedTeams = selectedTeams;
        return this;
    }

    public GitHubAddCopilotSeatsForTeamsPayload build() {
        return new GitHubAddCopilotSeatsForTeamsPayload(selectedTeams);
    }
}
