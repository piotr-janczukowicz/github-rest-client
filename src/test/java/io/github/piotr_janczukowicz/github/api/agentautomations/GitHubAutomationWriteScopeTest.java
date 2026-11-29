package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationWriteScopeTest extends AbstractOpenStringEnumTest<GitHubAutomationWriteScope> {

    GitHubAutomationWriteScopeTest() {
        super(
                GitHubAutomationWriteScope.class,
                GitHubAutomationWriteScope::of,
                GitHubAutomationWriteScope::value,
                "unknown-value",
                GitHubAutomationWriteScope.UNRECOGNIZED);
    }
}
