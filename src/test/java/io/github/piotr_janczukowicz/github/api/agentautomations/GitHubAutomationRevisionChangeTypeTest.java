package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationRevisionChangeTypeTest extends AbstractOpenStringEnumTest<GitHubAutomationRevisionChangeType> {

    GitHubAutomationRevisionChangeTypeTest() {
        super(
                GitHubAutomationRevisionChangeType.class,
                GitHubAutomationRevisionChangeType::of,
                GitHubAutomationRevisionChangeType::value,
                "unknown-value",
                GitHubAutomationRevisionChangeType.UNRECOGNIZED);
    }
}
