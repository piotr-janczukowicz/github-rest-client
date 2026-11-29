package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCodeScanningDefaultSetupOptionsMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutRunnerLabel_whenItIsNull() {
        final GitHubCodeScanningDefaultSetupOptions value = GitHubCodeScanningDefaultSetupOptionsBuilder.builder(
                        CodeSecurityCatalogFixtures.codeScanningDefaultSetupOptions())
                .runnerLabel(null)
                .build();
        final JsonNode expected = tree("code-scanning-default-setup-options-runner-label-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerLabelIsAbsent() {
        final GitHubCodeScanningDefaultSetupOptions decoded = decode(
                "code-scanning-default-setup-options-runner-label-absent.json",
                GitHubCodeScanningDefaultSetupOptions.class);

        assertThat(decoded.runnerLabel()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerLabelIsOfNull() {
        final GitHubCodeScanningDefaultSetupOptions value = GitHubCodeScanningDefaultSetupOptionsBuilder.builder(
                        CodeSecurityCatalogFixtures.codeScanningDefaultSetupOptions())
                .runnerLabel(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("code-scanning-default-setup-options-runner-label-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerLabelIsJsonNull() {
        final GitHubCodeScanningDefaultSetupOptions decoded = decode(
                "code-scanning-default-setup-options-runner-label-null.json",
                GitHubCodeScanningDefaultSetupOptions.class);

        assertThat(decoded.runnerLabel()).isEqualTo(OptionalNull.ofNull());
    }
}
