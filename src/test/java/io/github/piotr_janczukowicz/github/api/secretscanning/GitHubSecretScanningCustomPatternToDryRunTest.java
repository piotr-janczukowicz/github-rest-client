package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningCustomPatternToDryRunTest {

    @Test
    void constructor_shouldRefuseNull_whenCustomPatternVersionIsNull() {
        final GitHubSecretScanningCustomPatternToDryRunBuilder builder =
                GitHubSecretScanningCustomPatternToDryRunBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun())
                        .customPatternVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("customPatternVersion");
    }
}
