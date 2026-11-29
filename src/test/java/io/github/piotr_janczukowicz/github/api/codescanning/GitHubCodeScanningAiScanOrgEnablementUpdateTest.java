package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeScanningAiScanOrgEnablementUpdateTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubCodeScanningAiScanOrgEnablementUpdateBuilder builder =
                GitHubCodeScanningAiScanOrgEnablementUpdateBuilder.builder(
                                CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate())
                        .prScan(null)
                        .repositoryScan(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of prScan or repositoryScan is required");
    }

    private static GitHubCodeScanningAiScanOrgEnablementUpdateBuilder valid() {
        return GitHubCodeScanningAiScanOrgEnablementUpdateBuilder.builder(
                CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only pr scan is given",
                        valid().prScan(GitHubCodeScanningAiScanPrScan.ENABLED).repositoryScan(null)),
                Arguments.of(
                        "only repository scan is given",
                        valid().prScan(null).repositoryScan(GitHubCodeScanningAiScanPrScan.ENABLED)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCodeScanningAiScanOrgEnablementUpdateBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
