package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCommitStatusStateTest extends AbstractOpenStringEnumTest<GitHubCommitStatusState> {

    GitHubCommitStatusStateTest() {
        super(
                GitHubCommitStatusState.class,
                GitHubCommitStatusState::of,
                GitHubCommitStatusState::value,
                "unknown-value",
                GitHubCommitStatusState.UNRECOGNIZED);
    }
}
