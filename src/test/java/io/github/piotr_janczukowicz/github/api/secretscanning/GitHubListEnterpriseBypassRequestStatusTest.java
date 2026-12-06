package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseBypassRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseBypassRequestStatus> {

    GitHubListEnterpriseBypassRequestStatusTest() {
        super(
                GitHubListEnterpriseBypassRequestStatus.class,
                GitHubListEnterpriseBypassRequestStatus::of,
                GitHubListEnterpriseBypassRequestStatus::value,
                "unknown-value");
    }
}
