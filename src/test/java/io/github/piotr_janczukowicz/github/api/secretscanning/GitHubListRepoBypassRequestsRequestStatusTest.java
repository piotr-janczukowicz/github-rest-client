package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoBypassRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListRepoBypassRequestsRequestStatus> {

    GitHubListRepoBypassRequestsRequestStatusTest() {
        super(
                GitHubListRepoBypassRequestsRequestStatus.class,
                GitHubListRepoBypassRequestsRequestStatus::of,
                GitHubListRepoBypassRequestsRequestStatus::value,
                "unknown-value");
    }
}
