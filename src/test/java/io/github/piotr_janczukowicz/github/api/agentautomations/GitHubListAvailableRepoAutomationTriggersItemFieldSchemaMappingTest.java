package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitHubListAvailableRepoAutomationTriggersItemFieldSchemaMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitHubListAvailableRepoAutomationTriggersItemFieldSchema decoded = decode(
                "list-available-repo-automation-triggers-item-field-schema-unknown.json",
                GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class);

        assertThat(decoded).isInstanceOf(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "list-available-repo-automation-triggers-item-field-schema-unknown.json",
                GitHubListAvailableRepoAutomationTriggersItemFieldSchema.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("list-available-repo-automation-triggers-item-field-schema-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitHubListAvailableRepoAutomationTriggersItemFieldSchemaUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("list-available-repo-automation-triggers-item-field-schema-unknown.json"));
    }

    private record ListOf(List<GitHubListAvailableRepoAutomationTriggersItemFieldSchema> items) {}
}
