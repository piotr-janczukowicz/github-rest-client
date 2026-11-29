package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListRepoDismissalRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListRepoDismissalRequestsRequestStatus> {

    GitHubListRepoDismissalRequestsRequestStatusTest() {
        super(
                GitHubListRepoDismissalRequestsRequestStatus.class,
                GitHubListRepoDismissalRequestsRequestStatus::of,
                GitHubListRepoDismissalRequestsRequestStatus::value,
                "unknown-value");
    }
}
