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
class GitHubCodeScanningAnalysisTest {

    private static GitHubCodeScanningAnalysisBuilder valid() {
        return GitHubCodeScanningAnalysisBuilder.builder(CodeScanningCatalogFixtures.codeScanningAnalysis());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ref", valid().ref(null)),
                Arguments.of("commitSha", valid().commitSha(null)),
                Arguments.of("analysisKey", valid().analysisKey(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("error", valid().error(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("sarifId", valid().sarifId(null)),
                Arguments.of("tool", valid().tool(null)),
                Arguments.of("warning", valid().warning(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningAnalysisBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaIsTooShort() {
        final GitHubCodeScanningAnalysisBuilder builder = GitHubCodeScanningAnalysisBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAnalysis())
                .commitSha("000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommitShaHasTheMinimumLength() {
        final GitHubCodeScanningAnalysisBuilder builder = GitHubCodeScanningAnalysisBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAnalysis())
                .commitSha("0000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaIsTooLong() {
        final GitHubCodeScanningAnalysisBuilder builder = GitHubCodeScanningAnalysisBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAnalysis())
                .commitSha("0000000000000000000000000000000000000000" + "x".repeat(25));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitShaDoesNotMatchThePattern() {
        final GitHubCodeScanningAnalysisBuilder builder = GitHubCodeScanningAnalysisBuilder.builder(
                        CodeScanningCatalogFixtures.codeScanningAnalysis())
                .commitSha("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitSha");
    }
}
