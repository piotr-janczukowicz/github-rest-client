package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutomationTriggerFieldSchemaArrayItemsTypeTest
        extends AbstractOpenStringEnumTest<GitHubAutomationTriggerFieldSchemaArrayItemsType> {

    GitHubAutomationTriggerFieldSchemaArrayItemsTypeTest() {
        super(
                GitHubAutomationTriggerFieldSchemaArrayItemsType.class,
                GitHubAutomationTriggerFieldSchemaArrayItemsType::of,
                GitHubAutomationTriggerFieldSchemaArrayItemsType::value,
                "unknown-value",
                GitHubAutomationTriggerFieldSchemaArrayItemsType.UNRECOGNIZED);
    }
}
