package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotOrganizationReposOneDayReportFilterBuilder {

    private LocalDate day;

    private GitHubCopilotOrganizationReposOneDayReportFilterBuilder() {}

    public static GitHubCopilotOrganizationReposOneDayReportFilterBuilder builder() {
        return new GitHubCopilotOrganizationReposOneDayReportFilterBuilder();
    }

    public static GitHubCopilotOrganizationReposOneDayReportFilterBuilder builder(final GitHubCopilotOrganizationReposOneDayReportFilter from) {
        return new GitHubCopilotOrganizationReposOneDayReportFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotOrganizationReposOneDayReportFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotOrganizationReposOneDayReportFilter build() {
        return new GitHubCopilotOrganizationReposOneDayReportFilter(day);
    }
}
