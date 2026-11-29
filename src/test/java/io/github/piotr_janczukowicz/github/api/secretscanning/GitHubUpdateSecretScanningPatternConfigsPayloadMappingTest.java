package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateSecretScanningPatternConfigsPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutPatternConfigVersion_whenItIsNull() {
        final GitHubUpdateSecretScanningPatternConfigsPayload value =
                GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload())
                        .patternConfigVersion(null)
                        .build();
        final JsonNode expected =
                tree("update-secret-scanning-pattern-configs-payload-pattern-config-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenPatternConfigVersionIsAbsent() {
        final GitHubUpdateSecretScanningPatternConfigsPayload decoded = decode(
                "update-secret-scanning-pattern-configs-payload-pattern-config-version-absent.json",
                GitHubUpdateSecretScanningPatternConfigsPayload.class);

        assertThat(decoded.patternConfigVersion()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenPatternConfigVersionIsOfNull() {
        final GitHubUpdateSecretScanningPatternConfigsPayload value =
                GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload())
                        .patternConfigVersion(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-secret-scanning-pattern-configs-payload-pattern-config-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenPatternConfigVersionIsJsonNull() {
        final GitHubUpdateSecretScanningPatternConfigsPayload decoded = decode(
                "update-secret-scanning-pattern-configs-payload-pattern-config-version-null.json",
                GitHubUpdateSecretScanningPatternConfigsPayload.class);

        assertThat(decoded.patternConfigVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
