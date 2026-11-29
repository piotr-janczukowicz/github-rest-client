package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCommitStatusStateTest extends AbstractClosedStringEnumTest<GitHubCommitStatusState> {

    GitHubCommitStatusStateTest() {
        super(
                GitHubCommitStatusState.class,
                GitHubCommitStatusState::of,
                GitHubCommitStatusState::value,
                "unknown-value");
    }
}
