package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUsageReportExportListBuilder {

    private List<GitHubUsageReportExport> usageReportExports;

    private GitHubUsageReportExportListBuilder() {}

    public static GitHubUsageReportExportListBuilder builder() {
        return new GitHubUsageReportExportListBuilder();
    }

    public static GitHubUsageReportExportListBuilder builder(final GitHubUsageReportExportList from) {
        return new GitHubUsageReportExportListBuilder()
                .usageReportExports(from.usageReportExports());
    }

    public GitHubUsageReportExportListBuilder usageReportExports(final List<GitHubUsageReportExport> usageReportExports) {
        this.usageReportExports = usageReportExports;
        return this;
    }

    public GitHubUsageReportExportList build() {
        return new GitHubUsageReportExportList(usageReportExports);
    }
}
