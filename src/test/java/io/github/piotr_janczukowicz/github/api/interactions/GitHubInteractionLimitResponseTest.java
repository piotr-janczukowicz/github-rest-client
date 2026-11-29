package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubInteractionLimitResponseTest {

    private static GitHubInteractionLimitResponseBuilder valid() {
        return GitHubInteractionLimitResponseBuilder.builder(InteractionsCatalogFixtures.interactionLimitResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("limit", valid().limit(null)),
                Arguments.of("origin", valid().origin(null)),
                Arguments.of("expiresAt", valid().expiresAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubInteractionLimitResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
