package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListCopilotSeatsForEnterpriseResponseBuilder {

    private Integer totalSeats;
    private List<GitHubCopilotSeatDetails> seats;

    private GitHubListCopilotSeatsForEnterpriseResponseBuilder() {}

    public static GitHubListCopilotSeatsForEnterpriseResponseBuilder builder() {
        return new GitHubListCopilotSeatsForEnterpriseResponseBuilder();
    }

    public static GitHubListCopilotSeatsForEnterpriseResponseBuilder builder(final GitHubListCopilotSeatsForEnterpriseResponse from) {
        return new GitHubListCopilotSeatsForEnterpriseResponseBuilder()
                .totalSeats(from.totalSeats())
                .seats(from.seats());
    }

    public GitHubListCopilotSeatsForEnterpriseResponseBuilder totalSeats(final Integer totalSeats) {
        this.totalSeats = totalSeats;
        return this;
    }

    public GitHubListCopilotSeatsForEnterpriseResponseBuilder seats(final List<GitHubCopilotSeatDetails> seats) {
        this.seats = seats;
        return this;
    }

    public GitHubListCopilotSeatsForEnterpriseResponse build() {
        return new GitHubListCopilotSeatsForEnterpriseResponse(totalSeats, seats);
    }
}
