package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPorterLargeFileTest {

    private static GitHubPorterLargeFileBuilder valid() {
        return GitHubPorterLargeFileBuilder.builder(MigrationsCatalogFixtures.porterLargeFile());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("refName", valid().refName(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("oid", valid().oid(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPorterLargeFileBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
