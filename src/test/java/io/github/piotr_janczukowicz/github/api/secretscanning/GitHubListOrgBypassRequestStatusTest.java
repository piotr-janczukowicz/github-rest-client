package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgBypassRequestStatusTest extends AbstractClosedStringEnumTest<GitHubListOrgBypassRequestStatus> {

    GitHubListOrgBypassRequestStatusTest() {
        super(
                GitHubListOrgBypassRequestStatus.class,
                GitHubListOrgBypassRequestStatus::of,
                GitHubListOrgBypassRequestStatus::value,
                "unknown-value");
    }
}
