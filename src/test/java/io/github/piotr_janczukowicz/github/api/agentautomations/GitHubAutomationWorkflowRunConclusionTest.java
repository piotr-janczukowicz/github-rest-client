package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationWorkflowRunConclusionTest
        extends AbstractOpenStringEnumTest<GitHubAutomationWorkflowRunConclusion> {

    GitHubAutomationWorkflowRunConclusionTest() {
        super(
                GitHubAutomationWorkflowRunConclusion.class,
                GitHubAutomationWorkflowRunConclusion::of,
                GitHubAutomationWorkflowRunConclusion::value,
                "unknown-value",
                GitHubAutomationWorkflowRunConclusion.UNRECOGNIZED);
    }
}
