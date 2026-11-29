package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubHookDeliveryTest {

    private static GitHubHookDeliveryBuilder valid() {
        return GitHubHookDeliveryBuilder.builder(CommonCatalogFixtures.hookDelivery());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("guid", valid().guid(null)),
                Arguments.of("deliveredAt", valid().deliveredAt(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("event", valid().event(null)),
                Arguments.of("request", valid().request(null)),
                Arguments.of("response", valid().response(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubHookDeliveryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
