package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeownersErrorTest {

    private static GitHubCodeownersErrorBuilder valid() {
        return GitHubCodeownersErrorBuilder.builder(RepositoriesCatalogFixtures.codeownersError());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("kind", valid().kind(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("path", valid().path(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeownersErrorBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
