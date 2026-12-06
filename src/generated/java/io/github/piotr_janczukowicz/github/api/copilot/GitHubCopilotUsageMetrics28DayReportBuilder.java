package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubCopilotUsageMetrics28DayReportBuilder {

    private List<String> downloadLinks;
    private LocalDate reportStartDay;
    private LocalDate reportEndDay;

    private GitHubCopilotUsageMetrics28DayReportBuilder() {}

    public static GitHubCopilotUsageMetrics28DayReportBuilder builder() {
        return new GitHubCopilotUsageMetrics28DayReportBuilder();
    }

    public static GitHubCopilotUsageMetrics28DayReportBuilder builder(final GitHubCopilotUsageMetrics28DayReport from) {
        return new GitHubCopilotUsageMetrics28DayReportBuilder()
                .downloadLinks(from.downloadLinks())
                .reportStartDay(from.reportStartDay())
                .reportEndDay(from.reportEndDay());
    }

    public GitHubCopilotUsageMetrics28DayReportBuilder downloadLinks(final List<String> downloadLinks) {
        this.downloadLinks = downloadLinks;
        return this;
    }

    public GitHubCopilotUsageMetrics28DayReportBuilder reportStartDay(final LocalDate reportStartDay) {
        this.reportStartDay = reportStartDay;
        return this;
    }

    public GitHubCopilotUsageMetrics28DayReportBuilder reportEndDay(final LocalDate reportEndDay) {
        this.reportEndDay = reportEndDay;
        return this;
    }

    public GitHubCopilotUsageMetrics28DayReport build() {
        return new GitHubCopilotUsageMetrics28DayReport(downloadLinks, reportStartDay, reportEndDay);
    }
}
