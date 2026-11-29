package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubWorkflowStateTest extends AbstractOpenStringEnumTest<GitHubWorkflowState> {

    GitHubWorkflowStateTest() {
        super(
                GitHubWorkflowState.class,
                GitHubWorkflowState::of,
                GitHubWorkflowState::value,
                "unknown-value",
                GitHubWorkflowState.UNRECOGNIZED);
    }
}
