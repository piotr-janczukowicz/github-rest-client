package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAutomationListTypeTest extends AbstractClosedStringEnumTest<GitHubAutomationListType> {

    GitHubAutomationListTypeTest() {
        super(
                GitHubAutomationListType.class,
                GitHubAutomationListType::of,
                GitHubAutomationListType::value,
                "unknown-value");
    }
}
