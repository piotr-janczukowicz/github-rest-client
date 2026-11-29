package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeScanningVariantAnalysisSkippedRepositoriesTest {

    private static GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder valid() {
        return GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder.builder(
                CodeScanningCatalogFixtures.codeScanningVariantAnalysisSkippedRepositories());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("accessMismatchRepos", valid().accessMismatchRepos(null)),
                Arguments.of("notFoundRepos", valid().notFoundRepos(null)),
                Arguments.of("noCodeqlDbRepos", valid().noCodeqlDbRepos(null)),
                Arguments.of("overLimitRepos", valid().overLimitRepos(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningVariantAnalysisSkippedRepositoriesBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
