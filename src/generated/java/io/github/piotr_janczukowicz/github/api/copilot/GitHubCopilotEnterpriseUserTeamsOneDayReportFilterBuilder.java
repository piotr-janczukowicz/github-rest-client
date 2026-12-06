package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder {

    private LocalDate day;

    private GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder() {}

    public static GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder builder() {
        return new GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder();
    }

    public static GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder builder(final GitHubCopilotEnterpriseUserTeamsOneDayReportFilter from) {
        return new GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotEnterpriseUserTeamsOneDayReportFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotEnterpriseUserTeamsOneDayReportFilter build() {
        return new GitHubCopilotEnterpriseUserTeamsOneDayReportFilter(day);
    }
}
