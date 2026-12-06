package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitHubUsageReportExportBuilder {

    private String id;
    private GitHubUsageReportExportReportType reportType;
    private LocalDate startDate;
    private LocalDate endDate;
    private GitHubUsageReportExportStatus status;
    private List<String> downloadUrls;
    private Instant createdAt;
    private String actor;

    private GitHubUsageReportExportBuilder() {}

    public static GitHubUsageReportExportBuilder builder() {
        return new GitHubUsageReportExportBuilder();
    }

    public static GitHubUsageReportExportBuilder builder(final GitHubUsageReportExport from) {
        return new GitHubUsageReportExportBuilder()
                .id(from.id())
                .reportType(from.reportType())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .status(from.status())
                .downloadUrls(from.downloadUrls())
                .createdAt(from.createdAt())
                .actor(from.actor());
    }

    public GitHubUsageReportExportBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUsageReportExportBuilder reportType(final GitHubUsageReportExportReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitHubUsageReportExportBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubUsageReportExportBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitHubUsageReportExportBuilder status(final GitHubUsageReportExportStatus status) {
        this.status = status;
        return this;
    }

    public GitHubUsageReportExportBuilder downloadUrls(final List<String> downloadUrls) {
        this.downloadUrls = downloadUrls;
        return this;
    }

    public GitHubUsageReportExportBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubUsageReportExportBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubUsageReportExport build() {
        return new GitHubUsageReportExport(id, reportType, startDate, endDate, status, downloadUrls, createdAt, actor);
    }
}
