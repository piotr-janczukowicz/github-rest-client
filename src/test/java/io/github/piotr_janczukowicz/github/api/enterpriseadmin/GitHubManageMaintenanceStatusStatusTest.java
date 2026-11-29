package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageMaintenanceStatusStatusTest extends AbstractOpenStringEnumTest<GitHubManageMaintenanceStatusStatus> {

    GitHubManageMaintenanceStatusStatusTest() {
        super(
                GitHubManageMaintenanceStatusStatus.class,
                GitHubManageMaintenanceStatusStatus::of,
                GitHubManageMaintenanceStatusStatus::value,
                "unknown-value",
                GitHubManageMaintenanceStatusStatus.UNRECOGNIZED);
    }
}
