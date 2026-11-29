package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReviewBypassRequestStatusTest extends AbstractClosedStringEnumTest<GitHubReviewBypassRequestStatus> {

    GitHubReviewBypassRequestStatusTest() {
        super(
                GitHubReviewBypassRequestStatus.class,
                GitHubReviewBypassRequestStatus::of,
                GitHubReviewBypassRequestStatus::value,
                "unknown-value");
    }
}
