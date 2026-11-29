package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUsageReportExportReportTypeTest extends AbstractOpenStringEnumTest<GitHubUsageReportExportReportType> {

    GitHubUsageReportExportReportTypeTest() {
        super(
                GitHubUsageReportExportReportType.class,
                GitHubUsageReportExportReportType::of,
                GitHubUsageReportExportReportType::value,
                "unknown-value",
                GitHubUsageReportExportReportType.UNRECOGNIZED);
    }
}
