package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationReasoningEffortTest extends AbstractClosedStringEnumTest<GitHubAutomationReasoningEffort> {

    GitHubAutomationReasoningEffortTest() {
        super(
                GitHubAutomationReasoningEffort.class,
                GitHubAutomationReasoningEffort::of,
                GitHubAutomationReasoningEffort::value,
                "unknown-value");
    }
}
