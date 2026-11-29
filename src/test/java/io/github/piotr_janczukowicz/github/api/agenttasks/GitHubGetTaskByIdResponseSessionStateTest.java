package io.github.piotr_janczukowicz.github.api.agenttasks;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGetTaskByIdResponseSessionStateTest
        extends AbstractOpenStringEnumTest<GitHubGetTaskByIdResponseSessionState> {

    GitHubGetTaskByIdResponseSessionStateTest() {
        super(
                GitHubGetTaskByIdResponseSessionState.class,
                GitHubGetTaskByIdResponseSessionState::of,
                GitHubGetTaskByIdResponseSessionState::value,
                "unknown-value",
                GitHubGetTaskByIdResponseSessionState.UNRECOGNIZED);
    }
}
