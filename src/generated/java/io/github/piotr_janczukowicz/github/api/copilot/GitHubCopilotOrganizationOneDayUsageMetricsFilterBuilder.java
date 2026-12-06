package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder {

    private LocalDate day;

    private GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder() {}

    public static GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder builder() {
        return new GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder();
    }

    public static GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder builder(final GitHubCopilotOrganizationOneDayUsageMetricsFilter from) {
        return new GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotOrganizationOneDayUsageMetricsFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotOrganizationOneDayUsageMetricsFilter build() {
        return new GitHubCopilotOrganizationOneDayUsageMetricsFilter(day);
    }
}
