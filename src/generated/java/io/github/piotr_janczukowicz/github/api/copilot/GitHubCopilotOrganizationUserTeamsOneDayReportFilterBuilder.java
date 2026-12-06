package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder {

    private LocalDate day;

    private GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder() {}

    public static GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder builder() {
        return new GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder();
    }

    public static GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder builder(final GitHubCopilotOrganizationUserTeamsOneDayReportFilter from) {
        return new GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotOrganizationUserTeamsOneDayReportFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotOrganizationUserTeamsOneDayReportFilter build() {
        return new GitHubCopilotOrganizationUserTeamsOneDayReportFilter(day);
    }
}
