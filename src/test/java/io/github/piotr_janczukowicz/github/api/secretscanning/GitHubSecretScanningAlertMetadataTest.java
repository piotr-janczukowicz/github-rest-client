package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningAlertMetadataTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubSecretScanningAlertMetadataBuilder builder = GitHubSecretScanningAlertMetadataBuilder.builder(
                        SecretScanningCatalogFixtures.secretScanningAlertMetadata())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubSecretScanningAlertMetadataBuilder builder = GitHubSecretScanningAlertMetadataBuilder.builder(
                        SecretScanningCatalogFixtures.secretScanningAlertMetadata())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
