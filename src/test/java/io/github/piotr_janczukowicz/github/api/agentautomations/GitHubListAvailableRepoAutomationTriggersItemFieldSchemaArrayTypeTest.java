package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayTypeTest
        extends AbstractOpenStringEnumTest<GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType> {

    GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayTypeTest() {
        super(
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType.class,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType::of,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType::value,
                "unknown-value",
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArrayType.UNRECOGNIZED);
    }
}
