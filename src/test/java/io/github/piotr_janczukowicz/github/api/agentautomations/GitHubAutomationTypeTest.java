package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationTypeTest extends AbstractOpenStringEnumTest<GitHubAutomationType> {

    GitHubAutomationTypeTest() {
        super(
                GitHubAutomationType.class,
                GitHubAutomationType::of,
                GitHubAutomationType::value,
                "unknown-value",
                GitHubAutomationType.UNRECOGNIZED);
    }
}
