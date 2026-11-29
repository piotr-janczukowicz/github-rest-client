package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdatePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutSecurityAndAnalysis_whenItIsNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updatePayload())
                .securityAndAnalysis(null)
                .build();
        final JsonNode expected = tree("update-payload-security-and-analysis-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSecurityAndAnalysisIsAbsent() {
        final GitHubUpdatePayload decoded =
                decode("update-payload-security-and-analysis-absent.json", GitHubUpdatePayload.class);

        assertThat(decoded.securityAndAnalysis()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSecurityAndAnalysisIsOfNull() {
        final GitHubUpdatePayload value = GitHubUpdatePayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updatePayload())
                .securityAndAnalysis(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-payload-security-and-analysis-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSecurityAndAnalysisIsJsonNull() {
        final GitHubUpdatePayload decoded =
                decode("update-payload-security-and-analysis-null.json", GitHubUpdatePayload.class);

        assertThat(decoded.securityAndAnalysis()).isEqualTo(OptionalNull.ofNull());
    }
}
