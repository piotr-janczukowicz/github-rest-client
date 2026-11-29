package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningVariantAnalysisRepoTaskTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIsNull() {
        final GitHubCodeScanningVariantAnalysisRepoTaskBuilder builder =
                GitHubCodeScanningVariantAnalysisRepoTaskBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask())
                        .repository(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repository");
    }

    @Test
    void constructor_shouldRefuseNull_whenAnalysisStatusIsNull() {
        final GitHubCodeScanningVariantAnalysisRepoTaskBuilder builder =
                GitHubCodeScanningVariantAnalysisRepoTaskBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask())
                        .analysisStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("analysisStatus");
    }
}
