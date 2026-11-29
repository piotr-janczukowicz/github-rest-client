package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubMigrationTest {

    private static GitHubMigrationBuilder valid() {
        return GitHubMigrationBuilder.builder(MigrationsCatalogFixtures.migration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("guid", valid().guid(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("repositories", valid().repositories(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubMigrationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
