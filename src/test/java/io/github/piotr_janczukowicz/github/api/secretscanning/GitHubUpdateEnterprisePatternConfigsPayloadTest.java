package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterprisePatternConfigsPayloadTest {

    @Test
    void constructor_shouldCopyProviderPatternSettings_whenSourceChanges() {
        final List<GitHubUpdateEnterprisePatternConfigsProviderPatternSetting> source = new ArrayList<>(
                List.of(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsProviderPatternSetting()));
        final GitHubUpdateEnterprisePatternConfigsPayload value =
                GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload())
                        .providerPatternSettings(source)
                        .build();

        source.clear();

        assertThat(value.providerPatternSettings())
                .isEqualTo(
                        List.of(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsProviderPatternSetting()));
    }

    @Test
    void constructor_shouldCopyCustomPatternSettings_whenSourceChanges() {
        final List<GitHubUpdateEnterprisePatternConfigsCustomPatternSetting> source = new ArrayList<>(
                List.of(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting()));
        final GitHubUpdateEnterprisePatternConfigsPayload value =
                GitHubUpdateEnterprisePatternConfigsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload())
                        .customPatternSettings(source)
                        .build();

        source.clear();

        assertThat(value.customPatternSettings())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsCustomPatternSetting()));
    }
}
