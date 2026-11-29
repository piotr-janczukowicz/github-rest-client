package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateBudgetPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresAt_whenItIsNull() {
        final GitHubUpdateBudgetPayload value = GitHubUpdateBudgetPayloadBuilder.builder(
                        BillingCatalogFixtures.updateBudgetPayload())
                .expiresAt(null)
                .build();
        final JsonNode expected = tree("update-budget-payload-expires-at-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresAtIsAbsent() {
        final GitHubUpdateBudgetPayload decoded =
                decode("update-budget-payload-expires-at-absent.json", GitHubUpdateBudgetPayload.class);

        assertThat(decoded.expiresAt()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresAtIsOfNull() {
        final GitHubUpdateBudgetPayload value = GitHubUpdateBudgetPayloadBuilder.builder(
                        BillingCatalogFixtures.updateBudgetPayload())
                .expiresAt(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-budget-payload-expires-at-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresAtIsJsonNull() {
        final GitHubUpdateBudgetPayload decoded =
                decode("update-budget-payload-expires-at-null.json", GitHubUpdateBudgetPayload.class);

        assertThat(decoded.expiresAt()).isEqualTo(OptionalNull.ofNull());
    }
}
