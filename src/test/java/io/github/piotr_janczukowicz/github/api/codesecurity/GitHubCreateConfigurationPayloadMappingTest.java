package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateConfigurationPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCodeScanningOptions_whenItIsNull() {
        final GitHubCreateConfigurationPayload value = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .codeScanningOptions(null)
                .build();
        final JsonNode expected = tree("create-configuration-payload-code-scanning-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningOptionsIsAbsent() {
        final GitHubCreateConfigurationPayload decoded = decode(
                "create-configuration-payload-code-scanning-options-absent.json",
                GitHubCreateConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningOptionsIsOfNull() {
        final GitHubCreateConfigurationPayload value = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .codeScanningOptions(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-configuration-payload-code-scanning-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningOptionsIsJsonNull() {
        final GitHubCreateConfigurationPayload decoded = decode(
                "create-configuration-payload-code-scanning-options-null.json", GitHubCreateConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCodeScanningDefaultSetupOptions_whenItIsNull() {
        final GitHubCreateConfigurationPayload value = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .codeScanningDefaultSetupOptions(null)
                .build();
        final JsonNode expected = tree("create-configuration-payload-code-scanning-default-setup-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningDefaultSetupOptionsIsAbsent() {
        final GitHubCreateConfigurationPayload decoded = decode(
                "create-configuration-payload-code-scanning-default-setup-options-absent.json",
                GitHubCreateConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningDefaultSetupOptionsIsOfNull() {
        final GitHubCreateConfigurationPayload value = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .codeScanningDefaultSetupOptions(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("create-configuration-payload-code-scanning-default-setup-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningDefaultSetupOptionsIsJsonNull() {
        final GitHubCreateConfigurationPayload decoded = decode(
                "create-configuration-payload-code-scanning-default-setup-options-null.json",
                GitHubCreateConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isEqualTo(OptionalNull.ofNull());
    }
}
