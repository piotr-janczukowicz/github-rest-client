package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder {

    private Integer totalSeats;
    private List<GitHubCopilotSeatDetails> seats;

    private GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder() {}

    public static GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder builder() {
        return new GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder();
    }

    public static GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder builder(final GitHubGetCopilotSeatDetailsForEnterpriseUserResponse from) {
        return new GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder()
                .totalSeats(from.totalSeats())
                .seats(from.seats());
    }

    public GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder totalSeats(final Integer totalSeats) {
        this.totalSeats = totalSeats;
        return this;
    }

    public GitHubGetCopilotSeatDetailsForEnterpriseUserResponseBuilder seats(final List<GitHubCopilotSeatDetails> seats) {
        this.seats = seats;
        return this;
    }

    public GitHubGetCopilotSeatDetailsForEnterpriseUserResponse build() {
        return new GitHubGetCopilotSeatDetailsForEnterpriseUserResponse(totalSeats, seats);
    }
}
