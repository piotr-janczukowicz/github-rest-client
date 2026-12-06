package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateRepositoryPayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutSecurityAndAnalysis_whenItIsNull() {
        final GitHubUpdateRepositoryPayload value = GitHubUpdateRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updateRepositoryPayload())
                .securityAndAnalysis(null)
                .build();
        final JsonNode expected = tree("update-repository-payload-security-and-analysis-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenSecurityAndAnalysisIsAbsent() {
        final GitHubUpdateRepositoryPayload decoded = decode(
                "update-repository-payload-security-and-analysis-absent.json", GitHubUpdateRepositoryPayload.class);

        assertThat(decoded.securityAndAnalysis()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenSecurityAndAnalysisIsOfNull() {
        final GitHubUpdateRepositoryPayload value = GitHubUpdateRepositoryPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.updateRepositoryPayload())
                .securityAndAnalysis(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-repository-payload-security-and-analysis-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenSecurityAndAnalysisIsJsonNull() {
        final GitHubUpdateRepositoryPayload decoded = decode(
                "update-repository-payload-security-and-analysis-null.json", GitHubUpdateRepositoryPayload.class);

        assertThat(decoded.securityAndAnalysis()).isEqualTo(OptionalNull.ofNull());
    }
}
