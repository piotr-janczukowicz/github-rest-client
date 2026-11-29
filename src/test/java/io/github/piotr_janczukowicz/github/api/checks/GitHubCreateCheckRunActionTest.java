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
class GitHubCreateCheckRunActionTest {

    private static GitHubCreateCheckRunActionBuilder valid() {
        return GitHubCreateCheckRunActionBuilder.builder(ChecksCatalogFixtures.createCheckRunAction());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("label", valid().label(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("identifier", valid().identifier(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateCheckRunActionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenLabelIsTooLong() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .label("x".repeat(21));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLabelHasTheMaximumLength() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .label("x".repeat(20));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .description("x".repeat(41));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .description("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenIdentifierIsTooLong() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .identifier("x".repeat(21));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdentifierHasTheMaximumLength() {
        final GitHubCreateCheckRunActionBuilder builder = GitHubCreateCheckRunActionBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunAction())
                .identifier("x".repeat(20));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
