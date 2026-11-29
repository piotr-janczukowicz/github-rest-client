package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCreateConfigurationForEnterprisePayloadMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCodeScanningOptions_whenItIsNull() {
        final GitHubCreateConfigurationForEnterprisePayload value =
                GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload())
                        .codeScanningOptions(null)
                        .build();
        final JsonNode expected = tree("create-configuration-for-enterprise-payload-code-scanning-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningOptionsIsAbsent() {
        final GitHubCreateConfigurationForEnterprisePayload decoded = decode(
                "create-configuration-for-enterprise-payload-code-scanning-options-absent.json",
                GitHubCreateConfigurationForEnterprisePayload.class);

        assertThat(decoded.codeScanningOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningOptionsIsOfNull() {
        final GitHubCreateConfigurationForEnterprisePayload value =
                GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload())
                        .codeScanningOptions(OptionalNull.ofNull())
                        .build();
        final JsonNode expected = tree("create-configuration-for-enterprise-payload-code-scanning-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningOptionsIsJsonNull() {
        final GitHubCreateConfigurationForEnterprisePayload decoded = decode(
                "create-configuration-for-enterprise-payload-code-scanning-options-null.json",
                GitHubCreateConfigurationForEnterprisePayload.class);

        assertThat(decoded.codeScanningOptions()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutCodeScanningDefaultSetupOptions_whenItIsNull() {
        final GitHubCreateConfigurationForEnterprisePayload value =
                GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload())
                        .codeScanningDefaultSetupOptions(null)
                        .build();
        final JsonNode expected =
                tree("create-configuration-for-enterprise-payload-code-scanning-default-setup-options-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCodeScanningDefaultSetupOptionsIsAbsent() {
        final GitHubCreateConfigurationForEnterprisePayload decoded = decode(
                "create-configuration-for-enterprise-payload-code-scanning-default-setup-options-absent.json",
                GitHubCreateConfigurationForEnterprisePayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCodeScanningDefaultSetupOptionsIsOfNull() {
        final GitHubCreateConfigurationForEnterprisePayload value =
                GitHubCreateConfigurationForEnterprisePayloadBuilder.builder(
                                CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload())
                        .codeScanningDefaultSetupOptions(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("create-configuration-for-enterprise-payload-code-scanning-default-setup-options-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCodeScanningDefaultSetupOptionsIsJsonNull() {
        final GitHubCreateConfigurationForEnterprisePayload decoded = decode(
                "create-configuration-for-enterprise-payload-code-scanning-default-setup-options-null.json",
                GitHubCreateConfigurationForEnterprisePayload.class);

        assertThat(decoded.codeScanningDefaultSetupOptions()).isEqualTo(OptionalNull.ofNull());
    }
}
