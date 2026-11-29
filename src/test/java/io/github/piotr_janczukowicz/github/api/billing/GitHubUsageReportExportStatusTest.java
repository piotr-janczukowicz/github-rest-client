package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUsageReportExportStatusTest extends AbstractOpenStringEnumTest<GitHubUsageReportExportStatus> {

    GitHubUsageReportExportStatusTest() {
        super(
                GitHubUsageReportExportStatus.class,
                GitHubUsageReportExportStatus::of,
                GitHubUsageReportExportStatus::value,
                "unknown-value",
                GitHubUsageReportExportStatus.UNRECOGNIZED);
    }
}
