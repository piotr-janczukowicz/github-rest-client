package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateSecretScanningCustomPatternPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldWriteJsonNull_whenCustomPatternVersionIsOfNull() {
        final GitHubUpdateSecretScanningCustomPatternPayload value =
                GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload())
                        .customPatternVersion(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-secret-scanning-custom-pattern-payload-custom-pattern-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCustomPatternVersionIsJsonNull() {
        final GitHubUpdateSecretScanningCustomPatternPayload decoded = decode(
                "update-secret-scanning-custom-pattern-payload-custom-pattern-version-null.json",
                GitHubUpdateSecretScanningCustomPatternPayload.class);

        assertThat(decoded.customPatternVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
