package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseStateTest extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseState> {

    GitHubGetTaskByIdResponseStateTest() {
        super(
                GitHubGetTaskByIdResponseState.class,
                GitHubGetTaskByIdResponseState::of,
                GitHubGetTaskByIdResponseState::value,
                "unknown-value",
                GitHubGetTaskByIdResponseState.UNRECOGNIZED);
    }
}
