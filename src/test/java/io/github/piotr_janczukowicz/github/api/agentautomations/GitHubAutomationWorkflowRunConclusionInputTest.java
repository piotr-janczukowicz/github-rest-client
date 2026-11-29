package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationWorkflowRunConclusionInputTest
        extends AbstractClosedStringEnumTest<GitHubAutomationWorkflowRunConclusionInput> {

    GitHubAutomationWorkflowRunConclusionInputTest() {
        super(
                GitHubAutomationWorkflowRunConclusionInput.class,
                GitHubAutomationWorkflowRunConclusionInput::of,
                GitHubAutomationWorkflowRunConclusionInput::value,
                "unknown-value");
    }
}
