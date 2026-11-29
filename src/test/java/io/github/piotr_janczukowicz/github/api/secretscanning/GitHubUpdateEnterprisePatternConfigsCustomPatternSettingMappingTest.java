package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitHubUpdateEnterprisePatternConfigsCustomPatternSettingMappingTest extends GitHubMappingTest {

    @Test
    void encode_shouldLeaveOutCustomPatternVersion_whenItIsNull() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting value =
                GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting())
                        .customPatternVersion(null)
                        .build();
        final JsonNode expected =
                tree("update-enterprise-pattern-configs-custom-pattern-setting-custom-pattern-version-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenCustomPatternVersionIsAbsent() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting decoded = decode(
                "update-enterprise-pattern-configs-custom-pattern-setting-custom-pattern-version-absent.json",
                GitHubUpdateEnterprisePatternConfigsCustomPatternSetting.class);

        assertThat(decoded.customPatternVersion()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenCustomPatternVersionIsOfNull() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting value =
                GitHubUpdateEnterprisePatternConfigsCustomPatternSettingBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting())
                        .customPatternVersion(OptionalNull.ofNull())
                        .build();
        final JsonNode expected =
                tree("update-enterprise-pattern-configs-custom-pattern-setting-custom-pattern-version-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenCustomPatternVersionIsJsonNull() {
        final GitHubUpdateEnterprisePatternConfigsCustomPatternSetting decoded = decode(
                "update-enterprise-pattern-configs-custom-pattern-setting-custom-pattern-version-null.json",
                GitHubUpdateEnterprisePatternConfigsCustomPatternSetting.class);

        assertThat(decoded.customPatternVersion()).isEqualTo(OptionalNull.ofNull());
    }
}
