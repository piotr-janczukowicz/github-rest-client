package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCopilotSeatsForUsersResponseBuilder {

    private int seatsCreated;

    private GitHubAddCopilotSeatsForUsersResponseBuilder() {}

    public static GitHubAddCopilotSeatsForUsersResponseBuilder builder() {
        return new GitHubAddCopilotSeatsForUsersResponseBuilder();
    }

    public static GitHubAddCopilotSeatsForUsersResponseBuilder builder(final GitHubAddCopilotSeatsForUsersResponse from) {
        return new GitHubAddCopilotSeatsForUsersResponseBuilder()
                .seatsCreated(from.seatsCreated());
    }

    public GitHubAddCopilotSeatsForUsersResponseBuilder seatsCreated(final int seatsCreated) {
        this.seatsCreated = seatsCreated;
        return this;
    }

    public GitHubAddCopilotSeatsForUsersResponse build() {
        return new GitHubAddCopilotSeatsForUsersResponse(seatsCreated);
    }
}
