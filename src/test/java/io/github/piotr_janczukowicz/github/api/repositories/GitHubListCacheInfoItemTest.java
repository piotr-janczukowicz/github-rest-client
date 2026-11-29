package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubListCacheInfoItemTest {

    private static GitHubListCacheInfoItemBuilder valid() {
        return GitHubListCacheInfoItemBuilder.builder(RepositoriesCatalogFixtures.listCacheInfoItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("host", valid().host(null)),
                Arguments.of("location", valid().location(null)),
                Arguments.of("git", valid().git(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubListCacheInfoItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
