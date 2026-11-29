package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListIssuesStateTest extends AbstractClosedStringEnumTest<GitHubListIssuesState> {

    GitHubListIssuesStateTest() {
        super(GitHubListIssuesState.class, GitHubListIssuesState::of, GitHubListIssuesState::value, "unknown-value");
    }
}
