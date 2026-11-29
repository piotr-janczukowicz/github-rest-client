package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateTagPayloadTest {

    private static GitHubCreateTagPayloadBuilder valid() {
        return GitHubCreateTagPayloadBuilder.builder(GitDatabaseCatalogFixtures.createTagPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("tag", valid().tag(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("object", valid().object(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateTagPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
