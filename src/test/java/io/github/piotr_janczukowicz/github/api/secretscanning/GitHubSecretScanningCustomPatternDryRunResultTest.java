package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningCustomPatternDryRunResultTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubSecretScanningCustomPatternDryRunResultBuilder builder =
                GitHubSecretScanningCustomPatternDryRunResultBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternDryRunResult())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubSecretScanningCustomPatternDryRunResultBuilder builder =
                GitHubSecretScanningCustomPatternDryRunResultBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternDryRunResult())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
