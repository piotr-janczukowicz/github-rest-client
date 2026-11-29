package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueUpdateStateTest extends AbstractClosedStringEnumTest<GitHubIssueUpdateState> {

    GitHubIssueUpdateStateTest() {
        super(GitHubIssueUpdateState.class, GitHubIssueUpdateState::of, GitHubIssueUpdateState::value, "unknown-value");
    }
}
