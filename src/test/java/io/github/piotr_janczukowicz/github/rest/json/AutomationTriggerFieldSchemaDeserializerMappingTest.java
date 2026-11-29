package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.agentautomations.GitHubListAvailableRepoAutomationTriggersItemFieldSchema;
import io.github.piotr_janczukowicz.github.api.agentautomations.GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger;
import io.github.piotr_janczukowicz.github.api.agentautomations.GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString;
import io.github.piotr_janczukowicz.github.api.agentautomations.GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AutomationTriggerFieldSchemaDeserializerMappingTest extends GitHubMappingTest {

    @ParameterizedTest
    @CsvSource(
            delimiter = '|',
            value = {
                "automation-trigger-field-schema-string.json|GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString",
                "automation-trigger-field-schema-array.json|GitHubListAvailableRepoAutomationTriggersItemFieldSchemaArray",
                "automation-trigger-field-schema-integer.json|GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger"
            })
    void decode_shouldReturnTheKnownVariant_whenTypeIsKnown(final String resource, final String variant)
            throws ClassNotFoundException {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchema decoded =
                decode(resource, GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class);

        assertThat(decoded)
                .isInstanceOf(
                        Class.forName(GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class.getPackageName()
                                + "." + variant));
    }

    @Test
    void decode_shouldReturnUnknown_whenTypeIsNotKnown() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchema decoded = decode(
                "automation-trigger-field-schema-boolean-with-default.json",
                GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class);

        assertThat(decoded)
                .isEqualTo(new GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown(
                        Map.of("type", "boolean", "default", true)));
    }

    @Test
    void decode_shouldKeepTheOtherSchemas_whenOneListItemHasAnUnknownType() {
        final List<GitHubListAvailableRepoAutomationTriggersItemFieldSchema> decoded = decode(
                "automation-trigger-field-schemas-with-unknown-type.json",
                JsonTypes.listOf(GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class));

        assertThat(decoded)
                .hasSize(3)
                .hasOnlyElementsOfTypes(
                        GitHubListAvailableRepoAutomationTriggersItemFieldSchemaString.class,
                        GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown.class,
                        GitHubListAvailableRepoAutomationTriggersItemFieldSchemaInteger.class);
    }
}
