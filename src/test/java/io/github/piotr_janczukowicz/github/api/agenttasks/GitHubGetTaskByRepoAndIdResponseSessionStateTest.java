package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseSessionStateTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseSessionState> {

    GitHubGetTaskByRepoAndIdResponseSessionStateTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseSessionState.class,
                GitHubGetTaskByRepoAndIdResponseSessionState::of,
                GitHubGetTaskByRepoAndIdResponseSessionState::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseSessionState.UNRECOGNIZED);
    }
}
