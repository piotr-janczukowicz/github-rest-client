package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateEnterpriseConfigurationPayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCodeScanningDefaultSetupOptions_whenItIsNull() {
        final GitHubUpdateEnterpriseConfigurationPayload value =
                GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload())
                        .codeScanningDefaultSetupOptions(null)
                        .build();
        final JsonNode expected =
                tree("update-enterprise-configuration-payload-code-scanning-default-setup-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningDefaultSetupOptionsIsAbsent() {
        final GitHubUpdateEnterpriseConfigurationPayload decoded = decode(
                "update-enterprise-configuration-payload-code-scanning-default-setup-options-absent.json",
                GitHubUpdateEnterpriseConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningDefaultSetupOptionsIsOfNull() {
        final GitHubUpdateEnterpriseConfigurationPayload value =
                GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload())
                        .codeScanningDefaultSetupOptions(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-enterprise-configuration-payload-code-scanning-default-setup-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningDefaultSetupOptionsIsJsonNull() {
        final GitHubUpdateEnterpriseConfigurationPayload decoded = decode(
                "update-enterprise-configuration-payload-code-scanning-default-setup-options-null.json",
                GitHubUpdateEnterpriseConfigurationPayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCodeScanningOptions_whenItIsNull() {
        final GitHubUpdateEnterpriseConfigurationPayload value =
                GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload())
                        .codeScanningOptions(null)
                        .build();
        final JsonNode expected = tree("update-enterprise-configuration-payload-code-scanning-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningOptionsIsAbsent() {
        final GitHubUpdateEnterpriseConfigurationPayload decoded = decode(
                "update-enterprise-configuration-payload-code-scanning-options-absent.json",
                GitHubUpdateEnterpriseConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningOptionsIsOfNull() {
        final GitHubUpdateEnterpriseConfigurationPayload value =
                GitHubUpdateEnterpriseConfigurationPayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload())
                        .codeScanningOptions(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("update-enterprise-configuration-payload-code-scanning-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningOptionsIsJsonNull() {
        final GitHubUpdateEnterpriseConfigurationPayload decoded = decode(
                "update-enterprise-configuration-payload-code-scanning-options-null.json",
                GitHubUpdateEnterpriseConfigurationPayload.class);

        assertThat(decoded.codeScanningOptions()).isEqualTo(OptionalNull.ofNull());
    }
}
