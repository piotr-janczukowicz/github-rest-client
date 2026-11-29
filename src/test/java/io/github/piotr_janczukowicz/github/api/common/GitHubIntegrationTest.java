package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubIntegrationTest {

    private static GitHubIntegrationBuilder valid() {
        return GitHubIntegrationBuilder.builder(CommonCatalogFixtures.integration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("externalUrl", valid().externalUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("events", valid().events(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubIntegrationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
