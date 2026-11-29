package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationFailedReasonInputTest extends AbstractClosedStringEnumTest<GitHubAutomationFailedReasonInput> {

    GitHubAutomationFailedReasonInputTest() {
        super(
                GitHubAutomationFailedReasonInput.class,
                GitHubAutomationFailedReasonInput::of,
                GitHubAutomationFailedReasonInput::value,
                "unknown-value");
    }
}
