package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationIntervalCadenceTest extends AbstractOpenStringEnumTest<GitHubAutomationIntervalCadence> {

    GitHubAutomationIntervalCadenceTest() {
        super(
                GitHubAutomationIntervalCadence.class,
                GitHubAutomationIntervalCadence::of,
                GitHubAutomationIntervalCadence::value,
                "unknown-value",
                GitHubAutomationIntervalCadence.UNRECOGNIZED);
    }
}
