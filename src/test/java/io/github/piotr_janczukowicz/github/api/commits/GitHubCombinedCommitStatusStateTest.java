package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCombinedCommitStatusStateTest extends AbstractOpenStringEnumTest<GitHubCombinedCommitStatusState> {

    GitHubCombinedCommitStatusStateTest() {
        super(
                GitHubCombinedCommitStatusState.class,
                GitHubCombinedCommitStatusState::of,
                GitHubCombinedCommitStatusState::value,
                "unknown-value",
                GitHubCombinedCommitStatusState.UNRECOGNIZED);
    }
}
