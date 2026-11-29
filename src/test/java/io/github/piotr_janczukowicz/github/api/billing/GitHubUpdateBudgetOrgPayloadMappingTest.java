package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateBudgetOrgPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutExpiresAt_whenItIsNull() {
        final GitHubUpdateBudgetOrgPayload value = GitHubUpdateBudgetOrgPayloadBuilder.builder(
                        BillingCatalogFixtures.updateBudgetOrgPayload())
                .expiresAt(null)
                .build();
        final JsonNode expected = tree("update-budget-org-payload-expires-at-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenExpiresAtIsAbsent() {
        final GitHubUpdateBudgetOrgPayload decoded =
                decode("update-budget-org-payload-expires-at-absent.json", GitHubUpdateBudgetOrgPayload.class);

        assertThat(decoded.expiresAt()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenExpiresAtIsOfNull() {
        final GitHubUpdateBudgetOrgPayload value = GitHubUpdateBudgetOrgPayloadBuilder.builder(
                        BillingCatalogFixtures.updateBudgetOrgPayload())
                .expiresAt(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-budget-org-payload-expires-at-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenExpiresAtIsJsonNull() {
        final GitHubUpdateBudgetOrgPayload decoded =
                decode("update-budget-org-payload-expires-at-null.json", GitHubUpdateBudgetOrgPayload.class);

        assertThat(decoded.expiresAt()).isEqualTo(OptionalNull.ofNull());
    }
}
