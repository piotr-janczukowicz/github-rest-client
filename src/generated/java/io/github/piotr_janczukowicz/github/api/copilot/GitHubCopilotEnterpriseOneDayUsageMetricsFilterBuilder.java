package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder {

    private LocalDate day;

    private GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder() {}

    public static GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder builder() {
        return new GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder();
    }

    public static GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder builder(final GitHubCopilotEnterpriseOneDayUsageMetricsFilter from) {
        return new GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotEnterpriseOneDayUsageMetricsFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotEnterpriseOneDayUsageMetricsFilter build() {
        return new GitHubCopilotEnterpriseOneDayUsageMetricsFilter(day);
    }
}
