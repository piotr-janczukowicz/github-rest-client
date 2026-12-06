package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListEnterpriseDismissalRequestStatusTest
        extends AbstractClosedStringEnumTest<GitHubListEnterpriseDismissalRequestStatus> {

    GitHubListEnterpriseDismissalRequestStatusTest() {
        super(
                GitHubListEnterpriseDismissalRequestStatus.class,
                GitHubListEnterpriseDismissalRequestStatus::of,
                GitHubListEnterpriseDismissalRequestStatus::value,
                "unknown-value");
    }
}
