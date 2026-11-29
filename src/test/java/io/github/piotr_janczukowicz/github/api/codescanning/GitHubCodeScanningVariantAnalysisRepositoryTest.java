package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodeScanningVariantAnalysisRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCodeScanningVariantAnalysisRepositoryBuilder builder =
                GitHubCodeScanningVariantAnalysisRepositoryBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepository())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullNameIsNull() {
        final GitHubCodeScanningVariantAnalysisRepositoryBuilder builder =
                GitHubCodeScanningVariantAnalysisRepositoryBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepository())
                        .fullName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullName");
    }
}
