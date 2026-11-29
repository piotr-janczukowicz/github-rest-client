package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateSecretScanningPatternConfigsPayloadTest {

    @Test
    void constructor_shouldCopyProviderPatternSettings_whenSourceChanges() {
        final List<GitHubSecretScanningProviderPatternSetting> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningProviderPatternSetting()));
        final GitHubUpdateSecretScanningPatternConfigsPayload value =
                GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload())
                        .providerPatternSettings(source)
                        .build();

        source.clear();

        assertThat(value.providerPatternSettings())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningProviderPatternSetting()));
    }

    @Test
    void constructor_shouldCopyCustomPatternSettings_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternSetting> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternSetting()));
        final GitHubUpdateSecretScanningPatternConfigsPayload value =
                GitHubUpdateSecretScanningPatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload())
                        .customPatternSettings(source)
                        .build();

        source.clear();

        assertThat(value.customPatternSettings())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternSetting()));
    }
}
