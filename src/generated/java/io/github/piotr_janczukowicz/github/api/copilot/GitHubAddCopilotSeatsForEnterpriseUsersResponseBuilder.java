package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder {

    private int seatsCreated;

    private GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder() {}

    public static GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder builder() {
        return new GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder();
    }

    public static GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder builder(final GitHubAddCopilotSeatsForEnterpriseUsersResponse from) {
        return new GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder()
                .seatsCreated(from.seatsCreated());
    }

    public GitHubAddCopilotSeatsForEnterpriseUsersResponseBuilder seatsCreated(final int seatsCreated) {
        this.seatsCreated = seatsCreated;
        return this;
    }

    public GitHubAddCopilotSeatsForEnterpriseUsersResponse build() {
        return new GitHubAddCopilotSeatsForEnterpriseUsersResponse(seatsCreated);
    }
}
