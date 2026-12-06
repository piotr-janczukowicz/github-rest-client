package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoBypassRequestStatusTest extends AbstractClosedStringEnumTest<GitHubListRepoBypassRequestStatus> {

    GitHubListRepoBypassRequestStatusTest() {
        super(
                GitHubListRepoBypassRequestStatus.class,
                GitHubListRepoBypassRequestStatus::of,
                GitHubListRepoBypassRequestStatus::value,
                "unknown-value");
    }
}
