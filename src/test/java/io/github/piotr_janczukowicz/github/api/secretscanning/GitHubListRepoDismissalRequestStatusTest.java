package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoDismissalRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListRepoDismissalRequestStatus> {

    GitHubListRepoDismissalRequestStatusTest() {
        super(
                GitHubListRepoDismissalRequestStatus.class,
                GitHubListRepoDismissalRequestStatus::of,
                GitHubListRepoDismissalRequestStatus::value,
                "unknown-value");
    }
}
