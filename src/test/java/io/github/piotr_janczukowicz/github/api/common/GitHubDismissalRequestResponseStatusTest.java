package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDismissalRequestResponseStatusTest
        extends AbstractOpenStringEnumTest<GitHubDismissalRequestResponseStatus> {

    GitHubDismissalRequestResponseStatusTest() {
        super(
                GitHubDismissalRequestResponseStatus.class,
                GitHubDismissalRequestResponseStatus::of,
                GitHubDismissalRequestResponseStatus::value,
                "unknown-value",
                GitHubDismissalRequestResponseStatus.UNRECOGNIZED);
    }
}
