package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationRevisionEditorTypeTest extends AbstractOpenStringEnumTest<GitHubAutomationRevisionEditorType> {

    GitHubAutomationRevisionEditorTypeTest() {
        super(
                GitHubAutomationRevisionEditorType.class,
                GitHubAutomationRevisionEditorType::of,
                GitHubAutomationRevisionEditorType::value,
                "unknown-value",
                GitHubAutomationRevisionEditorType.UNRECOGNIZED);
    }
}
