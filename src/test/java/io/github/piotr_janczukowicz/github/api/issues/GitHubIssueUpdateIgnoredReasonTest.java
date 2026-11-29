package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueUpdateIgnoredReasonTest extends AbstractOpenStringEnumTest<GitHubIssueUpdateIgnoredReason> {

    GitHubIssueUpdateIgnoredReasonTest() {
        super(
                GitHubIssueUpdateIgnoredReason.class,
                GitHubIssueUpdateIgnoredReason::of,
                GitHubIssueUpdateIgnoredReason::value,
                "unknown-value",
                GitHubIssueUpdateIgnoredReason.UNRECOGNIZED);
    }
}
