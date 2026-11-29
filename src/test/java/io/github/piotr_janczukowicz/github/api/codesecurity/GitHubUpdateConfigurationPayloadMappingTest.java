package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateConfigurationPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCodeScanningDefaultSetupOptions_whenItIsNull() {
        final GitHubUpdateConfigurationPayload value = GitHubUpdateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.updateConfigurationPayload())
                .codeScanningDefaultSetupOptions(null)
                .build();
        final JsonNode expected = tree("update-configuration-payload-code-scanning-default-setup-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningDefaultSetupOptionsIsAbsent() {
        final GitHubUpdateConfigurationPayload decoded = decode(
                "update-configuration-payload-code-scanning-default-setup-options-absent.json",
                GitHubUpdateConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningDefaultSetupOptionsIsOfNull() {
        final GitHubUpdateConfigurationPayload value = GitHubUpdateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.updateConfigurationPayload())
                .codeScanningDefaultSetupOptions(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-configuration-payload-code-scanning-default-setup-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningDefaultSetupOptionsIsJsonNull() {
        final GitHubUpdateConfigurationPayload decoded = decode(
                "update-configuration-payload-code-scanning-default-setup-options-null.json",
                GitHubUpdateConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCodeScanningOptions_whenItIsNull() {
        final GitHubUpdateConfigurationPayload value = GitHubUpdateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.updateConfigurationPayload())
                .codeScanningOptions(null)
                .build();
        final JsonNode expected = tree("update-configuration-payload-code-scanning-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningOptionsIsAbsent() {
        final GitHubUpdateConfigurationPayload decoded = decode(
                "update-configuration-payload-code-scanning-options-absent.json",
                GitHubUpdateConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningOptionsIsOfNull() {
        final GitHubUpdateConfigurationPayload value = GitHubUpdateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.updateConfigurationPayload())
                .codeScanningOptions(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("update-configuration-payload-code-scanning-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningOptionsIsJsonNull() {
        final GitHubUpdateConfigurationPayload decoded = decode(
                "update-configuration-payload-code-scanning-options-null.json", GitHubUpdateConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isEqualTo(OptionalNull.ofNull());
    }
}
