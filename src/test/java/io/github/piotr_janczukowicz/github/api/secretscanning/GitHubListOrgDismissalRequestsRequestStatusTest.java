package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgDismissalRequestsRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListOrgDismissalRequestsRequestStatus> {

    GitHubListOrgDismissalRequestsRequestStatusTest() {
        super(
                GitHubListOrgDismissalRequestsRequestStatus.class,
                GitHubListOrgDismissalRequestsRequestStatus::of,
                GitHubListOrgDismissalRequestsRequestStatus::value,
                "unknown-value");
    }
}
