package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateDismissalRequestDismissedReasonTest
        extends AbstractClosedStringEnumTest<GitHubCreateDismissalRequestDismissedReason> {

    GitHubCreateDismissalRequestDismissedReasonTest() {
        super(
                GitHubCreateDismissalRequestDismissedReason.class,
                GitHubCreateDismissalRequestDismissedReason::of,
                GitHubCreateDismissalRequestDismissedReason::value,
                "unknown-value");
    }
}
