package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubBypassRequestStatusTest extends AbstractClosedStringEnumTest<GitHubBypassRequestStatus> {

    GitHubBypassRequestStatusTest() {
        super(
                GitHubBypassRequestStatus.class,
                GitHubBypassRequestStatus::of,
                GitHubBypassRequestStatus::value,
                "unknown-value");
    }
}
