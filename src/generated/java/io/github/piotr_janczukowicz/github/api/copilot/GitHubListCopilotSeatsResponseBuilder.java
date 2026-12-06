package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubListCopilotSeatsResponseBuilder {

    private Integer totalSeats;
    private List<GitHubCopilotSeatDetails> seats;

    private GitHubListCopilotSeatsResponseBuilder() {}

    public static GitHubListCopilotSeatsResponseBuilder builder() {
        return new GitHubListCopilotSeatsResponseBuilder();
    }

    public static GitHubListCopilotSeatsResponseBuilder builder(final GitHubListCopilotSeatsResponse from) {
        return new GitHubListCopilotSeatsResponseBuilder()
                .totalSeats(from.totalSeats())
                .seats(from.seats());
    }

    public GitHubListCopilotSeatsResponseBuilder totalSeats(final Integer totalSeats) {
        this.totalSeats = totalSeats;
        return this;
    }

    public GitHubListCopilotSeatsResponseBuilder seats(final List<GitHubCopilotSeatDetails> seats) {
        this.seats = seats;
        return this;
    }

    public GitHubListCopilotSeatsResponse build() {
        return new GitHubListCopilotSeatsResponse(totalSeats, seats);
    }
}
