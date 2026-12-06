package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListOrgDismissalRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListOrgDismissalRequestStatus> {

    GitHubListOrgDismissalRequestStatusTest() {
        super(
                GitHubListOrgDismissalRequestStatus.class,
                GitHubListOrgDismissalRequestStatus::of,
                GitHubListOrgDismissalRequestStatus::value,
                "unknown-value");
    }
}
