package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder {

    private int seatsCreated;

    private GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder() {}

    public static GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder builder() {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder();
    }

    public static GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder builder(final GitHubAddCopilotSeatsForEnterpriseTeamsResponse from) {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder()
                .seatsCreated(from.seatsCreated());
    }

    public GitHubAddCopilotSeatsForEnterpriseTeamsResponseBuilder seatsCreated(final int seatsCreated) {
        this.seatsCreated = seatsCreated;
        return this;
    }

    public GitHubAddCopilotSeatsForEnterpriseTeamsResponse build() {
        return new GitHubAddCopilotSeatsForEnterpriseTeamsResponse(seatsCreated);
    }
}
