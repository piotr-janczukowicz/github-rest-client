package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubThreadTest {

    private static GitHubThreadBuilder valid() {
        return GitHubThreadBuilder.builder(ActivityCatalogFixtures.thread());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("subject", valid().subject(null)),
                Arguments.of("reason", valid().reason(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("subscriptionUrl", valid().subscriptionUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubThreadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
