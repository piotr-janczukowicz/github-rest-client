package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningAutofixTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubCodeScanningAutofixBuilder builder = GitHubCodeScanningAutofixBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAutofix())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenStartedAtIsNull() {
        final GitHubCodeScanningAutofixBuilder builder = GitHubCodeScanningAutofixBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAutofix())
                .startedAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("startedAt");
    }
}
