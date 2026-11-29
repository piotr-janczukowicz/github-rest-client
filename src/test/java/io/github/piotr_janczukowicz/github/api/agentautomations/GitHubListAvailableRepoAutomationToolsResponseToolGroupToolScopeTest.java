package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScopeTest
        extends AbstractOpenStringEnumTest<GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope> {

    GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScopeTest() {
        super(
                GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope.class,
                GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope::of,
                GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope::value,
                "unknown-value",
                GitHubListAvailableRepoAutomationToolsResponseToolGroupToolScope.UNRECOGNIZED);
    }
}
