package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningAiScanEnablementTest {

    @Test
    void constructor_shouldRefuseNull_whenPrScanIsNull() {
        final GitHubCodeScanningAiScanEnablementBuilder builder = GitHubCodeScanningAiScanEnablementBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAiScanEnablement())
                .prScan(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("prScan");
    }
}
