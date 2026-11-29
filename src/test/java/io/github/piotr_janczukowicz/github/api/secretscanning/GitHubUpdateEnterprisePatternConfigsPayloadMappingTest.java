package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateEnterprisePatternConfigsPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutPatternConfigVersion_whenItIsNull() {
        final GitHubUpdateEnterprisePatternConfigsPayload value =
                GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload())
                        .patternConfigVersion(null)
                        .build();
        final JsonNode expected = tree("update-enterprise-pattern-configs-payload-pattern-config-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenPatternConfigVersionIsAbsent() {
        final GitHubUpdateEnterprisePatternConfigsPayload decoded = decode(
                "update-enterprise-pattern-configs-payload-pattern-config-version-absent.json",
                GitHubUpdateEnterprisePatternConfigsPayload.class);

        assertThat(decoded.patternConfigVersion()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenPatternConfigVersionIsOfNull() {
        final GitHubUpdateEnterprisePatternConfigsPayload value =
                GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload())
                        .patternConfigVersion(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("update-enterprise-pattern-configs-payload-pattern-config-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenPatternConfigVersionIsJsonNull() {
        final GitHubUpdateEnterprisePatternConfigsPayload decoded = decode(
                "update-enterprise-pattern-configs-payload-pattern-config-version-null.json",
                GitHubUpdateEnterprisePatternConfigsPayload.class);

        assertThat(decoded.patternConfigVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
