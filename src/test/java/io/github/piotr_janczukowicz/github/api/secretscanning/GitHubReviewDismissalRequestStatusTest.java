package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReviewDismissalRequestStatusTest extends AbstractClosedStringEnumTest<GitHubReviewDismissalRequestStatus> {

    GitHubReviewDismissalRequestStatusTest() {
        super(
                GitHubReviewDismissalRequestStatus.class,
                GitHubReviewDismissalRequestStatus::of,
                GitHubReviewDismissalRequestStatus::value,
                "unknown-value");
    }
}
