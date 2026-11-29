package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCreateTaskInRepoResponseStateTest extends AbstractOpenStringEnumTest<GitHubCreateTaskInRepoResponseState> {

    GitHubCreateTaskInRepoResponseStateTest() {
        super(
                GitHubCreateTaskInRepoResponseState.class,
                GitHubCreateTaskInRepoResponseState::of,
                GitHubCreateTaskInRepoResponseState::value,
                "unknown-value",
                GitHubCreateTaskInRepoResponseState.UNRECOGNIZED);
    }
}
