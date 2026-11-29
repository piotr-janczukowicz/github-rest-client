package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseDismissalRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseDismissalRequestsRequestStatus> {

    GitHubListEnterpriseDismissalRequestsRequestStatusTest() {
        super(
                GitHubListEnterpriseDismissalRequestsRequestStatus.class,
                GitHubListEnterpriseDismissalRequestsRequestStatus::of,
                GitHubListEnterpriseDismissalRequestsRequestStatus::value,
                "unknown-value");
    }
}
