package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerTypeTest
        extends AbstractOpenStringEnumTest<GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType> {

    GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerTypeTest() {
        super(
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType.class,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType::of,
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType::value,
                "unknown-value",
                GitHubListAvailableRepoAutomationTriggersItemFieldSchemaIntegerType.UNRECOGNIZED);
    }
}
