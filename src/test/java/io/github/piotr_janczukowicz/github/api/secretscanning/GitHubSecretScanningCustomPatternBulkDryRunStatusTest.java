package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningCustomPatternBulkDryRunStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder builder =
                GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder builder =
                GitHubSecretScanningCustomPatternBulkDryRunStatusBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternBulkDryRunStatus())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }
}
