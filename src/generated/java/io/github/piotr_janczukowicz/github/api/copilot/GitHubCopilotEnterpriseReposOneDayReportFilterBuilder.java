package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCopilotEnterpriseReposOneDayReportFilterBuilder {

    private LocalDate day;

    private GitHubCopilotEnterpriseReposOneDayReportFilterBuilder() {}

    public static GitHubCopilotEnterpriseReposOneDayReportFilterBuilder builder() {
        return new GitHubCopilotEnterpriseReposOneDayReportFilterBuilder();
    }

    public static GitHubCopilotEnterpriseReposOneDayReportFilterBuilder builder(final GitHubCopilotEnterpriseReposOneDayReportFilter from) {
        return new GitHubCopilotEnterpriseReposOneDayReportFilterBuilder()
                .day(from.day());
    }

    public GitHubCopilotEnterpriseReposOneDayReportFilterBuilder day(final LocalDate day) {
        this.day = day;
        return this;
    }

    public GitHubCopilotEnterpriseReposOneDayReportFilter build() {
        return new GitHubCopilotEnterpriseReposOneDayReportFilter(day);
    }
}
