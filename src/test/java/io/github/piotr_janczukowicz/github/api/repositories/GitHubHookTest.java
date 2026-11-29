package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubHookTest {

    private static GitHubHookBuilder valid() {
        return GitHubHookBuilder.builder(RepositoriesCatalogFixtures.hook());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("events", valid().events(null)),
                Arguments.of("config", valid().config(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("testUrl", valid().testUrl(null)),
                Arguments.of("pingUrl", valid().pingUrl(null)),
                Arguments.of("lastResponse", valid().lastResponse(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubHookBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
