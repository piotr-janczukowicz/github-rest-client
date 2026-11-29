package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCodeScanningDefaultSetupUpdateMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutRunnerLabel_whenItIsNull() {
        final GitHubCodeScanningDefaultSetupUpdate value = GitHubCodeScanningDefaultSetupUpdateBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate())
                .runnerLabel(null)
                .build();
        final JsonNode expected = tree("code-scanning-default-setup-update-runner-label-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenRunnerLabelIsAbsent() {
        final GitHubCodeScanningDefaultSetupUpdate decoded = decode(
                "code-scanning-default-setup-update-runner-label-absent.json",
                GitHubCodeScanningDefaultSetupUpdate.class);

        assertThat(decoded.runnerLabel()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenRunnerLabelIsOfNull() {
        final GitHubCodeScanningDefaultSetupUpdate value = GitHubCodeScanningDefaultSetupUpdateBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate())
                .runnerLabel(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("code-scanning-default-setup-update-runner-label-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenRunnerLabelIsJsonNull() {
        final GitHubCodeScanningDefaultSetupUpdate decoded = decode(
                "code-scanning-default-setup-update-runner-label-null.json",
                GitHubCodeScanningDefaultSetupUpdate.class);

        assertThat(decoded.runnerLabel()).isEqualTo(OptionalNull.ofNull());
    }
}
