package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeScanningVariantAnalysisTest {

    private static GitHubCodeScanningVariantAnalysisBuilder valid() {
        return GitHubCodeScanningVariantAnalysisBuilder.builder(
                CodeScanningCatalogFixtures.codeScanningVariantAnalysis());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("controllerRepo", valid().controllerRepo(null)),
                Arguments.of("actor", valid().actor(null)),
                Arguments.of("queryLanguage", valid().queryLanguage(null)),
                Arguments.of("queryPackUrl", valid().queryPackUrl(null)),
                Arguments.of("status", valid().status(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningVariantAnalysisBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
