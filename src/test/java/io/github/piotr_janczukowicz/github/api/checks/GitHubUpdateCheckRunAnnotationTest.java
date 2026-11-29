package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateCheckRunAnnotationTest {

    private static GitHubUpdateCheckRunAnnotationBuilder valid() {
        return GitHubUpdateCheckRunAnnotationBuilder.builder(ChecksCatalogFixtures.updateCheckRunAnnotation());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("path", valid().path(null)),
                Arguments.of("annotationLevel", valid().annotationLevel(null)),
                Arguments.of("message", valid().message(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateCheckRunAnnotationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenTitleIsTooLong() {
        final GitHubUpdateCheckRunAnnotationBuilder builder = GitHubUpdateCheckRunAnnotationBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunAnnotation())
                .title("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTitleHasTheMaximumLength() {
        final GitHubUpdateCheckRunAnnotationBuilder builder = GitHubUpdateCheckRunAnnotationBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunAnnotation())
                .title("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
