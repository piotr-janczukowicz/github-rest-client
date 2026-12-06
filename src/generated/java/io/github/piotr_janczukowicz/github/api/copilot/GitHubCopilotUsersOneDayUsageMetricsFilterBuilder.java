package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotUsersOneDayUsageMetricsFilterBuilder {

    private LocalDate day;

    private GitHubCopilotUsersOneDayUsageMetricsFilterBuilder() {}

    public static GitHubCopilotUsersOneDayUsageMetricsFilterBuilder builder() {
        return new GitHubCopilotUsersOneDayUsageMetricsFilterBuilder();
    }

    public static GitHubCopilotUsersOneDayUsageMetricsFilterBuilder builder(final GitHubCopilotUsersOneDayUsageMetricsFilter from) {
        return new GitHubCopilotUsersOneDayUsageMetricsFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotUsersOneDayUsageMetricsFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotUsersOneDayUsageMetricsFilter build() {
        return new GitHubCopilotUsersOneDayUsageMetricsFilter(day);
    }
}
