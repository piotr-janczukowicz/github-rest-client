package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseBypassRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseBypassRequestsRequestStatus> {

    GitHubListEnterpriseBypassRequestsRequestStatusTest() {
        super(
                GitHubListEnterpriseBypassRequestsRequestStatus.class,
                GitHubListEnterpriseBypassRequestsRequestStatus::of,
                GitHubListEnterpriseBypassRequestsRequestStatus::value,
                "unknown-value");
    }
}
