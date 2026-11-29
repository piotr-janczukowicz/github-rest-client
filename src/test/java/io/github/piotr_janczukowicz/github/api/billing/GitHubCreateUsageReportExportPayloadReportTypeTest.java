package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateUsageReportExportPayloadReportTypeTest
        extends AbstractClosedStringEnumTest<GitHubCreateUsageReportExportPayloadReportType> {

    GitHubCreateUsageReportExportPayloadReportTypeTest() {
        super(
                GitHubCreateUsageReportExportPayloadReportType.class,
                GitHubCreateUsageReportExportPayloadReportType::of,
                GitHubCreateUsageReportExportPayloadReportType::value,
                "unknown-value");
    }
}
