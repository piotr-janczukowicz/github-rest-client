package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgBypassRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListOrgBypassRequestsRequestStatus> {

    GitHubListOrgBypassRequestsRequestStatusTest() {
        super(
                GitHubListOrgBypassRequestsRequestStatus.class,
                GitHubListOrgBypassRequestsRequestStatus::of,
                GitHubListOrgBypassRequestsRequestStatus::value,
                "unknown-value");
    }
}
