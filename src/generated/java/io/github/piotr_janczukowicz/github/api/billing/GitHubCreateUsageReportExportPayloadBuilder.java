package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCreateUsageReportExportPayloadBuilder {

    private GitHubCreateUsageReportExportPayloadReportType reportType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean sendEmail;

    private GitHubCreateUsageReportExportPayloadBuilder() {}

    public static GitHubCreateUsageReportExportPayloadBuilder builder() {
        return new GitHubCreateUsageReportExportPayloadBuilder();
    }

    public static GitHubCreateUsageReportExportPayloadBuilder builder(final GitHubCreateUsageReportExportPayload from) {
        return new GitHubCreateUsageReportExportPayloadBuilder()
                .reportType(from.reportType())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .sendEmail(from.sendEmail());
    }

    public GitHubCreateUsageReportExportPayloadBuilder reportType(final GitHubCreateUsageReportExportPayloadReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitHubCreateUsageReportExportPayloadBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubCreateUsageReportExportPayloadBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitHubCreateUsageReportExportPayloadBuilder sendEmail(final Boolean sendEmail) {
        this.sendEmail = sendEmail;
        return this;
    }

    public GitHubCreateUsageReportExportPayload build() {
        return new GitHubCreateUsageReportExportPayload(reportType, startDate, endDate, sendEmail);
    }
}
