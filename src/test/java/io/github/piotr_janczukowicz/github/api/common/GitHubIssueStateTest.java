package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubIssueStateTest extends AbstractOpenStringEnumTest<GitHubIssueState> {

    GitHubIssueStateTest() {
        super(
                GitHubIssueState.class,
                GitHubIssueState::of,
                GitHubIssueState::value,
                "unknown-value",
                GitHubIssueState.UNRECOGNIZED);
    }
}
