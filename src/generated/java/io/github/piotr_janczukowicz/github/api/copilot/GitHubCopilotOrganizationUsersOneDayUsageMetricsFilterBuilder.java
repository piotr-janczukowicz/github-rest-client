package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder {

    private LocalDate day;

    private GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder() {}

    public static GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder builder() {
        return new GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder();
    }

    public static GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder builder(final GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter from) {
        return new GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotOrganizationUsersOneDayUsageMetricsFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter build() {
        return new GitHubCopilotOrganizationUsersOneDayUsageMetricsFilter(day);
    }
}
