package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCopilotSeatsForTeamsResponseBuilder {

    private int seatsCreated;

    private GitHubAddCopilotSeatsForTeamsResponseBuilder() {}

    public static GitHubAddCopilotSeatsForTeamsResponseBuilder builder() {
        return new GitHubAddCopilotSeatsForTeamsResponseBuilder();
    }

    public static GitHubAddCopilotSeatsForTeamsResponseBuilder builder(final GitHubAddCopilotSeatsForTeamsResponse from) {
        return new GitHubAddCopilotSeatsForTeamsResponseBuilder()
                .seatsCreated(from.seatsCreated());
    }

    public GitHubAddCopilotSeatsForTeamsResponseBuilder seatsCreated(final int seatsCreated) {
        this.seatsCreated = seatsCreated;
        return this;
    }

    public GitHubAddCopilotSeatsForTeamsResponse build() {
        return new GitHubAddCopilotSeatsForTeamsResponse(seatsCreated);
    }
}
