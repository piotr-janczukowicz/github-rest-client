package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationIntervalCadenceInputTest
        extends AbstractClosedStringEnumTest<GitHubAutomationIntervalCadenceInput> {

    GitHubAutomationIntervalCadenceInputTest() {
        super(
                GitHubAutomationIntervalCadenceInput.class,
                GitHubAutomationIntervalCadenceInput::of,
                GitHubAutomationIntervalCadenceInput::value,
                "unknown-value");
    }
}
