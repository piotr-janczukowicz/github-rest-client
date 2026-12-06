package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknownTest {

    @Test
    void toString_shouldNameTheKeysAndNoValue_whenTheBodyHoldsValues() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown unknown =
                new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown[propertyKeys=[key]]");
    }
}
