package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubCopilotUsageMetrics1DayReportBuilder {

    private List<String> downloadLinks;
    private LocalDate reportDay;

    private GitHubCopilotUsageMetrics1DayReportBuilder() {}

    public static GitHubCopilotUsageMetrics1DayReportBuilder builder() {
        return new GitHubCopilotUsageMetrics1DayReportBuilder();
    }

    public static GitHubCopilotUsageMetrics1DayReportBuilder builder(final GitHubCopilotUsageMetrics1DayReport from) {
        return new GitHubCopilotUsageMetrics1DayReportBuilder()
                .downloadLinks(from.downloadLinks())
                .reportDay(from.reportDay());
    }

    public GitHubCopilotUsageMetrics1DayReportBuilder downloadLinks(final List<String> downloadLinks) {
        this.downloadLinks = downloadLinks;
        return this;
    }

    public GitHubCopilotUsageMetrics1DayReportBuilder reportDay(final LocalDate reportDay) {
        this.reportDay = reportDay;
        return this;
    }

    public GitHubCopilotUsageMetrics1DayReport build() {
        return new GitHubCopilotUsageMetrics1DayReport(downloadLinks, reportDay);
    }
}
