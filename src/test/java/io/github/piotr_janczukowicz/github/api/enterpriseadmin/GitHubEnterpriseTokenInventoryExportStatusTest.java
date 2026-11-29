package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryExportStatusTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryExportStatus> {

    GitHubEnterpriseTokenInventoryExportStatusTest() {
        super(
                GitHubEnterpriseTokenInventoryExportStatus.class,
                GitHubEnterpriseTokenInventoryExportStatus::of,
                GitHubEnterpriseTokenInventoryExportStatus::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryExportStatus.UNRECOGNIZED);
    }
}
