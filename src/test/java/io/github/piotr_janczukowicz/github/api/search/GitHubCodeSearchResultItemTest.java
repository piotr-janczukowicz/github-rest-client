package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCodeSearchResultItemTest {

    private static GitHubCodeSearchResultItemBuilder valid() {
        return GitHubCodeSearchResultItemBuilder.builder(SearchCatalogFixtures.codeSearchResultItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("gitUrl", valid().gitUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("repository", valid().repository(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeSearchResultItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
