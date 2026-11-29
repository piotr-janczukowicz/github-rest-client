package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByRepoAndIdResponseStateTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByRepoAndIdResponseState> {

    GitHubGetTaskByRepoAndIdResponseStateTest() {
        super(
                GitHubGetTaskByRepoAndIdResponseState.class,
                GitHubGetTaskByRepoAndIdResponseState::of,
                GitHubGetTaskByRepoAndIdResponseState::value,
                "unknown-value",
                GitHubGetTaskByRepoAndIdResponseState.UNRECOGNIZED);
    }
}
