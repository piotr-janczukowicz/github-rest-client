package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageLicenseCheckStatusTest extends AbstractOpenStringEnumTest<GitHubManageLicenseCheckStatus> {

    GitHubManageLicenseCheckStatusTest() {
        super(
                GitHubManageLicenseCheckStatus.class,
                GitHubManageLicenseCheckStatus::of,
                GitHubManageLicenseCheckStatus::value,
                "unknown-value",
                GitHubManageLicenseCheckStatus.UNRECOGNIZED);
    }
}
