package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubCodeScanningOptionsMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutAllowAdvanced_whenItIsNull() {
        final GitHubCodeScanningOptions value = GitHubCodeScanningOptionsBuilder.builder(
                        CodeSecurityCatalogFixtures.codeScanningOptions())
                .allowAdvanced(null)
                .build();
        final JsonNode expected = tree("code-scanning-options-allow-advanced-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenAllowAdvancedIsAbsent() {
        final GitHubCodeScanningOptions decoded =
                decode("code-scanning-options-allow-advanced-absent.json", GitHubCodeScanningOptions.class);

        assertThat(decoded.allowAdvanced()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenAllowAdvancedIsOfNull() {
        final GitHubCodeScanningOptions value = GitHubCodeScanningOptionsBuilder.builder(
                        CodeSecurityCatalogFixtures.codeScanningOptions())
                .allowAdvanced(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("code-scanning-options-allow-advanced-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenAllowAdvancedIsJsonNull() {
        final GitHubCodeScanningOptions decoded =
                decode("code-scanning-options-allow-advanced-null.json", GitHubCodeScanningOptions.class);

        assertThat(decoded.allowAdvanced()).isEqualTo(OptionalNull.ofNull());
    }
}
