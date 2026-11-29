package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubSecretScanningCustomPatternSettingMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCustomPatternVersion_whenItIsNull() {
        final GitHubSecretScanningCustomPatternSetting value = GitHubSecretScanningCustomPatternSettingBuilder.builder(
                        SecretScanningCatalogFixtures.secretScanningCustomPatternSetting())
                .customPatternVersion(null)
                .build();
        final JsonNode expected = tree("secret-scanning-custom-pattern-setting-custom-pattern-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCustomPatternVersionIsAbsent() {
        final GitHubSecretScanningCustomPatternSetting decoded = decode(
                "secret-scanning-custom-pattern-setting-custom-pattern-version-absent.json",
                GitHubSecretScanningCustomPatternSetting.class);

        assertThat(decoded.customPatternVersion()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCustomPatternVersionIsOfNull() {
        final GitHubSecretScanningCustomPatternSetting value = GitHubSecretScanningCustomPatternSettingBuilder.builder(
                        SecretScanningCatalogFixtures.secretScanningCustomPatternSetting())
                .customPatternVersion(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("secret-scanning-custom-pattern-setting-custom-pattern-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCustomPatternVersionIsJsonNull() {
        final GitHubSecretScanningCustomPatternSetting decoded = decode(
                "secret-scanning-custom-pattern-setting-custom-pattern-version-null.json",
                GitHubSecretScanningCustomPatternSetting.class);

        assertThat(decoded.customPatternVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
